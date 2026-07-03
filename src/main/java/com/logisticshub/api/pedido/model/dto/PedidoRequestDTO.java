package com.logisticshub.api.pedido.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record PedidoRequestDTO(
    @Schema(description = "Nome do destinatário da carga", example = "Empresa XPTO Ltda")
    @NotBlank(message = "O destinatário é obrigatório") 
    String destinatario,
    
    @Schema(description = "Endereço completo para entrega", example = "Rua das Indústrias, 1000 - São Paulo, SP")
    @NotBlank(message = "O endereço de entrega é obrigatório") 
    String enderecoEntrega
) {}