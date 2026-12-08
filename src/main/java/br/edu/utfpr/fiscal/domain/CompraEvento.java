package br.edu.utfpr.fiscal.domain;

import java.util.List;

public record CompraEvento(Long compraId, double valor, List<ItemCompra> itens) {
}
