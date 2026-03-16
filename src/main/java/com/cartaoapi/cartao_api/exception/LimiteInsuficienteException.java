package com.cartaoapi.cartao_api.exception;

public class LimiteInsuficienteException extends RuntimeException{
    public LimiteInsuficienteException(String msg){
        super(msg);
    }
}
