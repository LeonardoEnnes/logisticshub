package com.logisticshub.api.rastreio.model.dto;

import java.time.LocalDateTime;
import com.logisticshub.api.rastreio.model.Rastreio;
import io.swagger.v3.oas.annotations.media.Schema;

public record RastreioResponseDTO(
    @Schema(description = "ID único do evento de rastreio", example = "105") 
    Long id, 
    
    @Schema(description = "ID do pedido associado", example = "1") 
    Long pedidoId, 
    
    @Schema(description = "Status da movimentação no momento do registro", example = "EM_TRANSITO") 
    String statusAtual, 
    
    @Schema(description = "Localização no momento do registro", example = "Centro de Distribuição - Cajamar/SP") 
    String localizacao, 
    
    @Schema(description = "Data e hora exata em que o evento foi registrado", example = "2026-07-03T14:30:00.000Z") 
    LocalDateTime dataAtualizacao
) {
    public RastreioResponseDTO(Rastreio rastreio) {
        this(rastreio.getId(), rastreio.getPedidoId(), rastreio.getStatusAtual(), rastreio.getLocalizacao(), rastreio.getDataAtualizacao());
    }
}