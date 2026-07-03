package com.logisticshub.api.rastreio.service;

import com.logisticshub.api.rastreio.model.Rastreio;
import com.logisticshub.api.rastreio.model.dto.RastreioRequestDTO;
import com.logisticshub.api.rastreio.model.dto.RastreioResponseDTO;
import com.logisticshub.api.rastreio.repository.RastreioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RastreioService {

    private final RastreioRepository repository;

    @Transactional
    public RastreioResponseDTO registrarEvento(RastreioRequestDTO dto) {
        Rastreio rastreio = new Rastreio();
        rastreio.setPedidoId(dto.pedidoId());
        rastreio.setStatusAtual(dto.statusAtual());
        rastreio.setLocalizacao(dto.localizacao());
        
        return new RastreioResponseDTO(repository.save(rastreio));
    }

    @Transactional(readOnly = true)
    public List<RastreioResponseDTO> buscarHistorico(Long pedidoId) {
        return repository.findByPedidoIdOrderByDataAtualizacaoDesc(pedidoId).stream()
                .map(RastreioResponseDTO::new)
                .toList();
    }
}