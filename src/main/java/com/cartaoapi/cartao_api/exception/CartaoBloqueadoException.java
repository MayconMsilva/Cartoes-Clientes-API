package com.cartaoapi.cartao_api.exception;

public class CartaoBloqueadoException extends RuntimeException{
    public CartaoBloqueadoException(String msg){
        super(msg);
    }
}
