# fiscal-service

Serviço fiscal do Projeto Prático 2 (TSIN36B).

Consome a fila `fila.fiscal`, gera a nota fiscal (numeração simulada) e:

- publica e-mail da nota em `fila.email`
- publica em `fila.entrega` para disponibilizar os produtos
- confirma a etapa em `fila.compra.concluida`

Porta: `8085`
