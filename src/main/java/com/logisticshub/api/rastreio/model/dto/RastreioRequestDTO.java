package com.logisticshub.api.rastreio.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RastreioRequestDTO(
    @NotNull(message = "O ID do pedido é obrigatório") Long pedidoId,
    @NotBlank(message = "O status é obrigatório") String statusAtual,
    @NotBlank(message = "A localização é obrigatória") String localizacao
) {}