package com.cartaoapi.cartao_api.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "clientes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    @NotBlank(message = "Nome é Obrigatório")
    private String nome;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "CPF é Obrigatório")
    @Size(min = 11, max = 11, message = "CPF deve ter 11 dígitos")
    private String cpf;


    @Column(nullable = false, unique = true)
    @NotBlank(message = "Email é Obrigatório")
    @Email(message = "Email Inválido")
    private String email;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @PrePersist
    protected void onCreate() {
        if (this.criadoEm == null) {
            this.criadoEm = LocalDateTime.now();
        }
    }

    //Um Cliente pode ter vários cartões
    // mappedBy = "cliente" -> o campo na entidade Cartao que faz a ligacao
    // cascade = ALL -> se deletar cliente, deleta os cartões junto
    // fetch = LAZY -> só carrega os cartoes quando você acessar .getCartoes()

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    @JsonManagedReference(value = "cliente-cartao")
    private List<Cartao> cartoes;
}
