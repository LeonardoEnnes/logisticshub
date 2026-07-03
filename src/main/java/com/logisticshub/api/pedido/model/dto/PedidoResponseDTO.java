package com.logisticshub.api.pedido.model.dto;

import com.logisticshub.api.pedido.model.Pedido;
import io.swagger.v3.oas.annotations.media.Schema;

public record PedidoResponseDTO(
    @Schema(description = "ID único do pedido gerado pelo banco", example = "1") 
    Long id, 
    
    @Schema(description = "Nome do destinatário da carga", example = "Empresa XPTO Ltda") 
    String destinatario, 
    
    @Schema(description = "Endereço completo para entrega", example = "Rua das Indústrias, 1000 - São Paulo, SP") 
    String enderecoEntrega, 
    
    @Schema(description = "Status atual do pedido", example = "CRIADO") 
    String status
) {
    public PedidoResponseDTO(Pedido pedido) {
        this(pedido.getId(), pedido.getDestinatario(), pedido.getEnderecoEntrega(), pedido.getStatus().name());
    }
}