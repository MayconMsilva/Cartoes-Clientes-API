package com.cartaoapi.cartao_api.service;


import com.cartaoapi.cartao_api.dto.CartaoRequestDTO;
import com.cartaoapi.cartao_api.dto.CompraRequestDTO;
import com.cartaoapi.cartao_api.exception.CartaoBloqueadoException;
import com.cartaoapi.cartao_api.exception.CartaoNaoEncontradoException;
import com.cartaoapi.cartao_api.exception.LimiteInsuficienteException;
import com.cartaoapi.cartao_api.model.Cartao;
import com.cartaoapi.cartao_api.model.Cliente;
import com.cartaoapi.cartao_api.model.Compra;
import com.cartaoapi.cartao_api.model.StatusCartao;
import com.cartaoapi.cartao_api.repositories.CartaoRepository;
import com.cartaoapi.cartao_api.repositories.CompraRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class CartaoService {

    @Autowired
    private CartaoRepository cartaoRepository;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private CompraRepository compraRepository;


    // Gera o número de Cartão automaticamente
    private String gerarNumeroCartao(){
        Random random = new Random();
        String numero;

        do {
            numero = String.format("4%03d-%04d-%04d-%04d", random.nextInt(1000),
                    random.nextInt(10000), random.nextInt(10000), random.nextInt(10000));
        } while (cartaoRepository.existsByNumeroCartao(numero));
        return numero;
    }

    // Método para Emitir Cartão
    public Cartao emitirCartao(CartaoRequestDTO dto){
        Cliente cliente = clienteService.buscarPorId(dto.getClienteId());
        
        // Validar que cliente foi encontrado
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não pôde ser carregado");
        }

        Cartao cartao = Cartao.builder()
                .cliente(cliente)
                .numeroCartao(gerarNumeroCartao())
                .limiteTotal(dto.getLimiteTotal())
                .limiteDisponivel(dto.getLimiteTotal())// Começa com Limite Cheio
                .dataVencimento(LocalDate.now().withDayOfMonth(15))//vence todo dia 15
                .status(StatusCartao.ATIVO)
                .build();
        
        // Validar antes de salvar
        if (cartao.getCliente() == null) {
            throw new IllegalStateException("Cliente é nulo após build do cartão");
        }

        return cartaoRepository.save(cartao);
    }



    // Método para Buscar Cartão
    private Cartao buscarCartao(UUID id){
        return cartaoRepository.findById(id)
                .orElseThrow(() -> new CartaoNaoEncontradoException("Cartão Não Encontrado" + id));
    }


    @Transactional
    public Compra realizarCompra(CompraRequestDTO dto){
        Cartao cartao = buscarCartao(dto.getCartaoId());


        // 1: Cartão Precisa estar ativo
        if (cartao.getStatus() != StatusCartao.ATIVO){
            throw new CartaoBloqueadoException("Cartão está " + cartao.getStatus());
        }

        // 2: Limite disponível deve ser suficiente
        if(cartao.getLimiteDisponivel().compareTo(dto.getValor()) < 0){
            throw new LimiteInsuficienteException(
                    String.format("Limite Insuficiente. Disponível R$ %.2f", cartao.getLimiteDisponivel())
            );
        }

        // Deduz o limite
        cartao.setLimiteDisponivel(cartao.getLimiteDisponivel().subtract(dto.getValor()));
        cartaoRepository.save(cartao);

        // Registra a Compra
        Compra compra = Compra.builder()
                .cartao(cartao)
                .descricao(dto.getDescricao())
                .valor(dto.getValor())
                .categoria(dto.getCategoria())
                .status("APROVADA")
                .build();

        return compraRepository.save(compra);
    }

    // Fatura = todas as compras do mês atual

    public Map<String, Object> consultaratura(UUID cartaoId){
        Cartao cartao = buscarCartao(cartaoId);


        LocalDateTime inicioDoMes = LocalDateTime.now().withDayOfMonth(1).withHour(0).withMinute(0);
        LocalDateTime fimDoMes = LocalDateTime.now().withDayOfMonth(
                LocalDateTime.now().toLocalDate().lengthOfMonth()
        ).withHour(23).withMinute(59);

        List<Compra> compras = compraRepository
                .findByCartaoIdAndPeriodo(cartaoId, inicioDoMes, fimDoMes);

        BigDecimal total = compras.stream()
                .map(Compra::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> fatura = new LinkedHashMap<>();
        fatura.put("cartao", cartao.getNumeroCartao());
        fatura.put("vencimento", cartao.getDataVencimento());
        fatura.put("limiteTotal", cartao.getLimiteTotal());
        fatura.put("limiteDisponivel", cartao.getLimiteDisponivel());
        fatura.put("totalFatura", total);
        fatura.put("compras", compras);
        return fatura;
    }


    @Transactional
    public Cartao alterarStatus(UUID cartaoId, String novoStatus){
        Cartao cartao = buscarCartao(cartaoId);
        cartao.setStatus(StatusCartao.valueOf(novoStatus.toUpperCase()));
        return cartaoRepository.save(cartao);
    }


    public Cartao pagarFatura(UUID cartaoId, BigDecimal valorPagamento){
        Cartao cartao = buscarCartao(cartaoId);

        //Limite Disponivel não pode ultrapassar o total
        BigDecimal novoLimite = cartao.getLimiteDisponivel().add(valorPagamento);
        if(novoLimite.compareTo(cartao.getLimiteTotal()) > 0){
            novoLimite = cartao.getLimiteTotal();
        }

        cartao.setLimiteDisponivel(novoLimite);
        return cartaoRepository.save(cartao);
    }

}
