package com.logisticshub.api.rastreio.repository;

import com.logisticshub.api.rastreio.model.Rastreio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RastreioRepository extends JpaRepository<Rastreio, Long> {
    List<Rastreio> findByPedidoIdOrderByDataAtualizacaoDesc(Long pedidoId);
}
