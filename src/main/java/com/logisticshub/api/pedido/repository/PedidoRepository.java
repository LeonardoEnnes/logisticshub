package com.logisticshub.api.pedido.repository;

import com.logisticshub.api.pedido.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}