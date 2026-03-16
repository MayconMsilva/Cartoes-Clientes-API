package com.cartaoapi.cartao_api.service;


import com.cartaoapi.cartao_api.dto.ClienteRequestDto;
import com.cartaoapi.cartao_api.exception.ClienteNaoEncontradoException;
import com.cartaoapi.cartao_api.model.Cliente;
import com.cartaoapi.cartao_api.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;


    public Cliente cadastrar(ClienteRequestDto dto){
        if(clienteRepository.existsByCpf(dto.getCpf()))
            throw new IllegalArgumentException("CPF Já Cadastrado");
        if(clienteRepository.existsByEmail(dto.getEmail()))
            throw new IllegalArgumentException("Email Já Cadastrado");


        Cliente cliente = Cliente.builder()
                .nome(dto.getNome())
                .cpf(dto.getCpf())
                .email(dto.getEmail())
                .build();

        return clienteRepository.save(cliente);
    }

    public Cliente buscarPorId(UUID id){
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente Não Encontrado" + id));
    }
}
