package com.logisticshub.api.rastreio.model.dto;

import java.time.LocalDateTime;
import com.logisticshub.api.rastreio.model.Rastreio;

public record RastreioResponseDTO(Long id, Long pedidoId, String statusAtual, String localizacao, LocalDateTime dataAtualizacao) {
    public RastreioResponseDTO(Rastreio rastreio) {
        this(rastreio.getId(), rastreio.getPedidoId(), rastreio.getStatusAtual(), rastreio.getLocalizacao(), rastreio.getDataAtualizacao());
    }
}