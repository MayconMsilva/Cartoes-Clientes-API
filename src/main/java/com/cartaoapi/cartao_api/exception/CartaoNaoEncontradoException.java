package com.cartaoapi.cartao_api.exception;

public class CartaoNaoEncontradoException extends RuntimeException{
    public CartaoNaoEncontradoException (String msg){
        super(msg);
    }
}
