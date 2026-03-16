package com.cartaoapi.cartao_api.controllers;


import com.cartaoapi.cartao_api.dto.ClienteRequestDto;
import com.cartaoapi.cartao_api.model.Cliente;
import com.cartaoapi.cartao_api.service.ClienteService;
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
    public Cliente cadastrar(@Valid @RequestBody ClienteRequestDto dto){
        return clienteService.cadastrar(dto);
    }


    @GetMapping("/{id}")
    public Cliente buscar(@PathVariable UUID id){
        return clienteService.buscarPorId(id);
    }
}
