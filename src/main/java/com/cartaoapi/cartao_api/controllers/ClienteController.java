package com.cartaoapi.cartao_api.controllers;


import com.cartaoapi.cartao_api.dto.ClienteRequestDto;
import com.cartaoapi.cartao_api.model.Cliente;
import com.cartaoapi.cartao_api.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {


    @Autowired
    private ClienteService clienteService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastrar Cliente", description = "Cadastre um Novo Cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente Cadastrado com Sucesso"),
            @ApiResponse(responseCode = "404", description = "Dados Inválidos"),
            @ApiResponse(responseCode = "409", description = "CPF já Cadastrados")
    })
    public Cliente cadastrar(@Valid @RequestBody ClienteRequestDto dto){
        return clienteService.cadastrar(dto);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Buscar Cliente ", description = "Buscar Cliente por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente Econtrado com Sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente não existe"),

    })
    public Cliente buscar(@PathVariable UUID id){
        return clienteService.buscarPorId(id);
    }
}
