package com.example.demo.exception;

public class EmpleadoNoEncontradoException extends RuntimeException {

    public EmpleadoNoEncontradoException(String message) {
        super(message);
    }
}