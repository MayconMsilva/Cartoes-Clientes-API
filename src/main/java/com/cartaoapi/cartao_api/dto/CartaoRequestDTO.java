package com.cartaoapi.cartao_api.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class CartaoRequestDTO {

    @NotNull(message = "ID do Cliente é Obrigatório")
    private UUID clienteId;

    @NotNull
    @DecimalMin(value = "100.00", message = "Limite Mínimo é R$ 100,00")
    private BigDecimal limiteTotal;
}
