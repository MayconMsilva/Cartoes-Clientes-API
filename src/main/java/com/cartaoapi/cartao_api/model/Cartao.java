package com.cartaoapi.cartao_api.model;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "cartoes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cartao {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    // Muitos cartões pertencem a um cliente
    // @ManyToOne é o lado "dono" do relacionamento
    // FetchType.LAZY -> só carrega o cliente quando acessar .getCliente()


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente", nullable = false)
    @ToString.Exclude
    private Cliente cliente;

    @Column(name = "numero_cartao", nullable = false, unique = true)
    private String numeroCartao;


    @Column(name = "limite_total", nullable = false)
    private BigDecimal limiteTotal;

    @Column(name = "limite_disponivel", nullable = false)
    private BigDecimal limiteDisponivel;

    @Column(name = "data_vencimento", nullable = false)
    private LocalDate dataVencimento;

    @Enumerated(EnumType.STRING)
    private StatusCartao status = StatusCartao.ATIVO;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm = LocalDateTime.now();


    @OneToMany(mappedBy = "cartao", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Compra> compras;
}
