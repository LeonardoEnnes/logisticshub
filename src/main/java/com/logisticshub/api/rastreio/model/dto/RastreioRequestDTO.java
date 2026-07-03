package com.logisticshub.api.rastreio.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RastreioRequestDTO(
    @Schema(description = "ID do pedido associado a este evento", example = "1")
    @NotNull(message = "O ID do pedido é obrigatório") 
    Long pedidoId,
    
    @Schema(description = "Status atualizado da movimentação", example = "EM_TRANSITO")
    @NotBlank(message = "O status é obrigatório") 
    String statusAtual,
    
    @Schema(description = "Localização atual da carga", example = "Centro de Distribuição - Cajamar/SP")
    @NotBlank(message = "A localização é obrigatória") 
    String localizacao
) {}