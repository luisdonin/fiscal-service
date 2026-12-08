package br.edu.utfpr.fiscal.messaging;

import br.edu.utfpr.fiscal.config.RabbitConfig;
import br.edu.utfpr.fiscal.domain.CompraEvento;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class FiscalConsumer {

    private static final Logger log = LoggerFactory.getLogger(FiscalConsumer.class);

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;
    private final AtomicLong sequenciaNota = new AtomicLong(1000);

    public FiscalConsumer(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @RabbitListener(queues = RabbitConfig.FILA_FISCAL)
    public void receber(String mensagem) {
        try {
            CompraEvento evento = objectMapper.readValue(mensagem, CompraEvento.class);
            String numeroNota = "NF-" + sequenciaNota.incrementAndGet();
            log.info("Nota fiscal {} gerada para a compra {} no valor de R$ {}", numeroNota, evento.compraId(), evento.valor());
            String emailNota = objectMapper.writeValueAsString(Map.of(
                    "tipo", "NOTA_FISCAL",
                    "compraId", evento.compraId(),
                    "mensagem", "Nota fiscal " + numeroNota + " disponivel"));
            rabbitTemplate.convertAndSend(RabbitConfig.FILA_EMAIL, emailNota);
            rabbitTemplate.convertAndSend(RabbitConfig.FILA_ENTREGA, mensagem);
            rabbitTemplate.convertAndSend(RabbitConfig.FILA_COMPRA_CONCLUIDA,
                    objectMapper.writeValueAsString(new Confirmacao(evento.compraId(), "FISCAL")));
        } catch (Exception e) {
            log.error("Erro ao emitir nota fiscal", e);
            throw new IllegalStateException(e);
        }
    }

    public record Confirmacao(Long compraId, String etapa) {
    }
}
