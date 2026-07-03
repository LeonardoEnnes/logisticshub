package com.logisticshub.api.pedido.model.dto;

import com.logisticshub.api.pedido.model.Pedido;

public record PedidoResponseDTO(Long id, String destinatario, String enderecoEntrega, String status) {
    public PedidoResponseDTO(Pedido pedido) {
        this(pedido.getId(), pedido.getDestinatario(), pedido.getEnderecoEntrega(), pedido.getStatus().name());
    }
}