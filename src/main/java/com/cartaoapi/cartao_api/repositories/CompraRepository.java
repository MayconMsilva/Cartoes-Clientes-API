package com.cartaoapi.cartao_api.repositories;


import com.cartaoapi.cartao_api.model.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface CompraRepository extends JpaRepository<Compra, UUID> {

    // Compras de um cartão num período (para montar a fatura)
    // @Query: quando o nome do método ficaria complexo demais, escrevemos o JPQL na mão
    // JPQL usa nomes das classes Java, não nomes das tabelas SQL

    @Query("SELECT c FROM Compra c WHERE c.cartao.id = :cartaoId" +
            " AND c.realizadaEm BETWEEN :inicio AND :fim" + " ORDER BY c.realizadaEm DESC")
    List<Compra> findByCartaoIdAndPeriodo(UUID cartaoId, LocalDateTime inicio, LocalDateTime fim);
}
