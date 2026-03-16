package com.cartaoapi.cartao_api.exception;



public class ClienteNaoEncontradoException extends RuntimeException{
    public ClienteNaoEncontradoException(String msg){
        super(msg);
    }
}
