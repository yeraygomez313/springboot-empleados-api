package com.example.demo.exception;

public class DepartamentoNoEncontradoException
        extends RuntimeException {

    public DepartamentoNoEncontradoException(String mensaje) {

        super(mensaje);

    }

}