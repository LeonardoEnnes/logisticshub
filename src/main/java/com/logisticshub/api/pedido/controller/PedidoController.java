package com.logisticshub.api.pedido.controller;

import com.logisticshub.api.pedido.model.dto.PedidoRequestDTO;
import com.logisticshub.api.pedido.model.dto.PedidoResponseDTO;
import com.logisticshub.api.pedido.service.PedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService service;

    @PostMapping
    @Operation(summary = "Cria um novo pedido", description = "Registra um pedido no sistema com status inicial CRIADO")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Pedido criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos")
    })
    public ResponseEntity<PedidoResponseDTO> criar(@RequestBody @Valid PedidoRequestDTO dto) {
        PedidoResponseDTO response = service.criarPedido(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response); 
    }

    @GetMapping
    @Operation(summary = "Lista todos os pedidos", description = "Retorna uma lista com todos os pedidos cadastrados")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    public ResponseEntity<List<PedidoResponseDTO>> listar() {
        return ResponseEntity.ok(service.listarPedidos());
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Atualiza o status do pedido", description = "Modifica o status atual de um pedido existente (PUT)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Pedido não encontrado")
    })
    public ResponseEntity<PedidoResponseDTO> atualizarStatus(
            @PathVariable Long id, 
            @RequestParam String novoStatus) {
        return ResponseEntity.ok(service.atualizarStatus(id, novoStatus));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta um pedido", description = "Remove fisicamente um pedido do banco de dados (DELETE)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Pedido removido com sucesso (Sem conteúdo no retorno)"),
        @ApiResponse(responseCode = "404", description = "Pedido não encontrado")
    })
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletarPedido(id);
        return ResponseEntity.noContent().build(); 
    }
}