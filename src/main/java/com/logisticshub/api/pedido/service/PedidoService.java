package com.logisticshub.api.pedido.service;

import com.logisticshub.api.pedido.model.Pedido;
import com.logisticshub.api.pedido.model.dto.PedidoRequestDTO;
import com.logisticshub.api.pedido.model.dto.PedidoResponseDTO;
import com.logisticshub.api.pedido.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository repository;

    @Transactional
    public PedidoResponseDTO criarPedido(PedidoRequestDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setDestinatario(dto.destinatario());
        pedido.setEnderecoEntrega(dto.enderecoEntrega());
        pedido.setStatus(Pedido.StatusPedido.CRIADO);

        Pedido pedidoSalvo = repository.save(pedido);
        return new PedidoResponseDTO(pedidoSalvo);
    }

    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarPedidos() {
        return repository.findAll().stream()
                .map(PedidoResponseDTO::new)
                .toList();
    }

    @Transactional
    public PedidoResponseDTO atualizarStatus(Long id, String novoStatus) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado com ID: " + id));
        
        try {
            pedido.setStatus(Pedido.StatusPedido.valueOf(novoStatus.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Status inválido. Use: CRIADO, EM_TRANSITO, ENTREGUE ou CANCELADO");
        }
        
        return new PedidoResponseDTO(repository.save(pedido));
    }

    @Transactional
    public void deletarPedido(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Pedido não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }
}