package com.logisticshub.api.rastreio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "rastreios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Rastreio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long pedidoId;

    @Column(nullable = false)
    private String statusAtual;

    @Column(nullable = false)
    private String localizacao;

    @Column(nullable = false)
    private LocalDateTime dataAtualizacao = LocalDateTime.now();
}