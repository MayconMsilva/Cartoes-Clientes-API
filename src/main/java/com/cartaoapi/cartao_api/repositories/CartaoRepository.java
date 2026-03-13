package com.cartaoapi.cartao_api.repositories;


import com.cartaoapi.cartao_api.model.Cartao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CartaoRepository  extends JpaRepository<Cartao, UUID> {
    List<Cartao> findByClienteId(UUID clienteId);
    boolean existsByNumeroCartao(String numeroCartao);
}
