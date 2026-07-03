package com.logisticshub.api.pedido.model.dto;

import jakarta.validation.constraints.NotBlank;

public record PedidoRequestDTO(
    @NotBlank(message = "O destinatário é obrigatório") String destinatario,
    @NotBlank(message = "O endereço de entrega é obrigatório") String enderecoEntrega
) {}