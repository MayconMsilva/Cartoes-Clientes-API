package com.cartaoapi.cartao_api.controllers;


import com.cartaoapi.cartao_api.dto.CartaoRequestDTO;
import com.cartaoapi.cartao_api.dto.CompraRequestDTO;
import com.cartaoapi.cartao_api.model.Cartao;
import com.cartaoapi.cartao_api.model.Compra;
import com.cartaoapi.cartao_api.service.CartaoService;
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
    public Cartao emitir(@Valid @RequestBody CartaoRequestDTO dto){
        return cartaoService.emitirCartao(dto);
    }

    @PostMapping("/compra")
    public Compra comprar(@Valid @RequestBody CompraRequestDTO dto){
        return cartaoService.realizarCompra(dto);
    }

    @GetMapping("/{id}/fatura")
    public Map<String, Object> fatura(@PathVariable UUID id){
        return cartaoService.consultaratura(id);
    }

    @PatchMapping("/{id}/status")
    public Cartao alterarStatus(@PathVariable UUID id, @RequestParam String status){
        return cartaoService.alterarStatus(id, status);
    }

    @PostMapping("/{id}/pagamento")
    public Cartao pagarFatura(@PathVariable UUID id, @RequestParam BigDecimal valor){
        return cartaoService.pagarFatura(id, valor);
    }
}
