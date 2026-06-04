package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class DepartamentoRequestDTO {

    @NotBlank
    private String nombre;

    public String getNombre() {
        return nombre;
    }

}