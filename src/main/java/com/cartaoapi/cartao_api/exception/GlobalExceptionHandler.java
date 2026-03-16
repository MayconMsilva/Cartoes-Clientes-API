package com.cartaoapi.cartao_api.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    public Map<String, Object> handlerValidation(MethodArgumentNotValidException ex){
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("status", 400);
        response.put("erro", "Dados Inválidos");

        Map<String, String> campos = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> campos.put(e.getField(), e.getDefaultMessage()));

        response.put("campos", campos);
        return response;
    }

    private Map<String, Object> erroResponse(int status, String mensagem){
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("status", status);
        response.put("erro", mensagem);
        return response;
    }

    @ExceptionHandler(ClienteNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleCliente(ClienteNaoEncontradoException ex){
        return erroResponse(404, ex.getMessage());
    }

    @ExceptionHandler(CartaoNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleCartao(CartaoNaoEncontradoException ex){
        return erroResponse(404,ex.getMessage());
    }

    @ExceptionHandler(LimiteInsuficienteException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public Map<String, Object> handleLimite(LimiteInsuficienteException ex){
        return erroResponse(422, ex.getMessage());
    }

    @ExceptionHandler(CartaoBloqueadoException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public Map<String, Object> handleBloqueado(CartaoBloqueadoException ex){
        return erroResponse(422, ex.getMessage());
    }



}
