package com.logisticshub.api.rastreio.controller;

import com.logisticshub.api.rastreio.model.dto.RastreioRequestDTO;
import com.logisticshub.api.rastreio.model.dto.RastreioResponseDTO;
import com.logisticshub.api.rastreio.service.RastreioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rastreio")
@RequiredArgsConstructor
public class RastreioController {

    private final RastreioService service;

    @PostMapping
    public ResponseEntity<RastreioResponseDTO> registrar(@RequestBody @Valid RastreioRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrarEvento(dto));
    }

    @GetMapping("/{pedidoId}")
    public ResponseEntity<List<RastreioResponseDTO>> historico(@PathVariable Long pedidoId) {
        return ResponseEntity.ok(service.buscarHistorico(pedidoId));
    }
}