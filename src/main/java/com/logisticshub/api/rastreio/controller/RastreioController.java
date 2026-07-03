package com.logisticshub.api.rastreio.controller;

import com.logisticshub.api.rastreio.model.dto.RastreioRequestDTO;
import com.logisticshub.api.rastreio.model.dto.RastreioResponseDTO;
import com.logisticshub.api.rastreio.service.RastreioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rastreio")
@RequiredArgsConstructor
@Tag(name = "Rastreio", description = "Endpoints para registro e consulta de histórico de movimentações de pedidos")
public class RastreioController {

    private final RastreioService service;

    @PostMapping
    @Operation(summary = "Registrar novo evento de rastreio", description = "Adiciona um novo status e localização ao histórico de um pedido específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Evento de rastreio registrado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados do evento inválidos")
    })
    public ResponseEntity<RastreioResponseDTO> registrar(@RequestBody @Valid RastreioRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrarEvento(dto));
    }

    @GetMapping("/{pedidoId}")
    @Operation(summary = "Consultar histórico do pedido", description = "Retorna todos os eventos de rastreio associados a um determinado ID de pedido")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Histórico recuperado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Pedido não encontrado")
    })
    public ResponseEntity<List<RastreioResponseDTO>> historico(@PathVariable Long pedidoId) {
        return ResponseEntity.ok(service.buscarHistorico(pedidoId));
    }
}