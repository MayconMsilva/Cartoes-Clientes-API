package com.cartaoapi.cartao_api.model;


import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "compras")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Compra {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Muitas compras pertencem a um cartao

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cartao_id", nullable = false)
    @ToString.Exclude
    @JsonBackReference(value = "cartao-compras")
    private Cartao cartao;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private String categoria;

    @Column(nullable = false)
    private String status = "APROVADA";

    @Column(name = "realizada_em", nullable = false)
    private LocalDateTime realizadaEm;

    @PrePersist
    protected void onCreate() {
        if (this.realizadaEm == null) {
            this.realizadaEm = LocalDateTime.now();
        }
    }
}
