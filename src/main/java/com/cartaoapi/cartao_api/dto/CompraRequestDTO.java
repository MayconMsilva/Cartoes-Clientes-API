package com.cartaoapi.cartao_api.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class CompraRequestDTO {

    @NotNull(message = "ID do Cartão é Obrigatório")
    private UUID cartaoId;

    @NotBlank(message = "Descrição é Obrigatória")
    private String descricao;

    @NotNull
    @DecimalMin(value = "0.01", message = "Valor Mínimo é R$ 0,01")
    private BigDecimal valor;

    @NotBlank(message = "Categoria é Obrigatória")
    private String categoria;
}
