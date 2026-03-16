package com.cartaoapi.cartao_api.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClienteRequestDto {


    @NotBlank(message = "Nome é Obrigatório")
    private String nome;


    @NotBlank(message = "CPF é Obrigatório")
    @Size(min = 11, max = 11, message = "CPF deve ter 11 digítos")
    private String cpf;


    @NotBlank(message = "Email é Obrigatório")
    private String email;
}
