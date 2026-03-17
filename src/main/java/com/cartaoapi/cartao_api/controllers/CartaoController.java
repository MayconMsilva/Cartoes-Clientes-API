package com.cartaoapi.cartao_api.controllers;


import com.cartaoapi.cartao_api.dto.CartaoRequestDTO;
import com.cartaoapi.cartao_api.dto.CompraRequestDTO;
import com.cartaoapi.cartao_api.model.Cartao;
import com.cartaoapi.cartao_api.model.Compra;
import com.cartaoapi.cartao_api.service.CartaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/cartoes")

public class CartaoController {

    @Autowired
    private CartaoService cartaoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Emitir Novo Cartão", description = "Emita um Novo Cartão")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cartão Criado com Sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente Não Existe"),
            @ApiResponse(responseCode = "409", description = "Limite Inválido")
    })
    public Cartao emitir(@Valid @RequestBody CartaoRequestDTO dto){
        return cartaoService.emitirCartao(dto);
    }




    @PostMapping("/compra")
    @Operation(summary = "Realizar uma Compra", description = "Realize uma Compra")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Compra Realizada com Sucesso"),

    })
    public Compra comprar(@Valid @RequestBody CompraRequestDTO dto){
        return cartaoService.realizarCompra(dto);
    }



    @GetMapping("/{id}/fatura")
    @Operation(summary = "Ver Fatura", description = "Veja sua Fatura")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Fatura Encontrada"),

    })
    public Map<String, Object> fatura(@PathVariable UUID id){
        return cartaoService.consultaratura(id);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Ver Status", description = "Altere seu Status")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Status Mudado com Sucesso"),

    })
    public Cartao alterarStatus(@PathVariable UUID id, @RequestParam String status){
        return cartaoService.alterarStatus(id, status);
    }

    @PostMapping("/{id}/pagamento")
    @Operation(summary = "Pagamento", description = "Pague sua Fatura")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Fatura Paga com Sucesso"),

    })
    public Cartao pagarFatura(@PathVariable UUID id, @RequestParam BigDecimal valor){
        return cartaoService.pagarFatura(id, valor);
    }
}
