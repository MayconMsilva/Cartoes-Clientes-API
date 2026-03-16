package com.cartaoapi.cartao_api.service;

import com.cartaoapi.cartao_api.dto.CompraRequestDTO;
import com.cartaoapi.cartao_api.exception.CartaoBloqueadoException;
import com.cartaoapi.cartao_api.exception.CartaoNaoEncontradoException;
import com.cartaoapi.cartao_api.exception.LimiteInsuficienteException;
import com.cartaoapi.cartao_api.model.Cartao;
import com.cartaoapi.cartao_api.model.Compra;
import com.cartaoapi.cartao_api.model.StatusCartao;
import com.cartaoapi.cartao_api.repositories.CartaoRepository;
import com.cartaoapi.cartao_api.repositories.CompraRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CartaoServiceTest {

    @InjectMocks
    private CartaoService cartaoService;

    @Mock
    private CartaoRepository cartaoRepository;

    @Mock
    private CompraRepository compraRepository;

    @Mock
    private ClienteService clienteService;


    private Cartao cartaoAtivo;
    private CompraRequestDTO compraDTO;

    @BeforeEach
    void setUp(){
        cartaoAtivo = new Cartao();
        cartaoAtivo.setId(UUID.randomUUID());
        cartaoAtivo.setStatus(StatusCartao.ATIVO);
        cartaoAtivo.setLimiteTotal(new BigDecimal("1000.00"));
        cartaoAtivo.setLimiteDisponivel(new BigDecimal("1000.00"));


        compraDTO = new CompraRequestDTO();
        compraDTO.setCartaoId(cartaoAtivo.getId());
        compraDTO.setDescricao("Supermercado");
        compraDTO.setValor(new BigDecimal("200.00"));
        compraDTO.setCategoria("ALIMENTACAO");
    }


    @Test
    @DisplayName("Deve Aprovar compra quando há limite suficiente")
    void deveAprovarCompraComLimiteSuficiente() {
        // Arrange: Configura o mock para retornar nosso cartao
        when(cartaoRepository.findById(cartaoAtivo.getId()))
                .thenReturn(Optional.of(cartaoAtivo));
        when(compraRepository.save(any())).thenAnswer(i -> i.getArgument(0));
        when(cartaoRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        // ACT: Executa o método
        Compra resultado = cartaoService.realizarCompra(compraDTO);


        // ASSERT: verifica o resultado
        assertNotNull(resultado);
        assertEquals(new BigDecimal("200.00"), resultado.getValor());
        assertEquals(new BigDecimal("800.00"), cartaoAtivo.getLimiteDisponivel());

    }


    @Test
    @DisplayName("Deve lançar exceção quando limite for insuficiente")
    void deveLancarExcecaoComLimiteInsuficiente(){
        cartaoAtivo.setLimiteDisponivel(new BigDecimal("100.00"));
        when(cartaoRepository.findById(any())).thenReturn(Optional.of(cartaoAtivo));


        //assertThrows verifica que a exceção correta foi lançada
        LimiteInsuficienteException ex = assertThrows(
                LimiteInsuficienteException.class,
                () -> cartaoService.realizarCompra(compraDTO)
        );

        assertTrue(ex.getMessage().contains("Limite Insuficiente"));
    }


    @Test
    @DisplayName("Deve Lançar exceção quando cartão estiver bloqueado")
    void deveLancarExcecaoComCartaoBloqueado(){
        cartaoAtivo.setStatus(StatusCartao.BLOQUEADO);
        when(cartaoRepository.findById(any())).thenReturn(Optional.of(cartaoAtivo));

        assertThrows(
                CartaoBloqueadoException.class,
                () -> cartaoService.realizarCompra(compraDTO)
        );
    }

    @Test
    @DisplayName("Deve Lançar exceççao quando cartão não for encontrado")
    void deveLancarExcecaoQuandoCartaoNaoExistir(){
        when(cartaoRepository.findById(any())).thenReturn(Optional.empty());


        assertThrows(
                CartaoNaoEncontradoException.class,
                () -> cartaoService.realizarCompra(compraDTO)
        );
    }



}