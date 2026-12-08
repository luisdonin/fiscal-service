package br.edu.utfpr.fiscal.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String FILA_FISCAL = "fila.fiscal";
    public static final String FILA_ENTREGA = "fila.entrega";
    public static final String FILA_EMAIL = "fila.email";
    public static final String FILA_COMPRA_CONCLUIDA = "fila.compra.concluida";

    @Bean
    public Queue filaFiscal() {
        return new Queue(FILA_FISCAL, true);
    }

    @Bean
    public Queue filaEntrega() {
        return new Queue(FILA_ENTREGA, true);
    }

    @Bean
    public Queue filaEmail() {
        return new Queue(FILA_EMAIL, true);
    }

    @Bean
    public Queue filaCompraConcluida() {
        return new Queue(FILA_COMPRA_CONCLUIDA, true);
    }
}
