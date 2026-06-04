package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class EmpleadoRequestDTO {

    @NotBlank
    private String nombre;

    @Email
    @NotBlank
    private String correo;

    private Long departamentoId;

    public String getNombre() {

        return nombre;

    }

    public String getCorreo() {

        return correo;

    }

    public Long getDepartamentoId() {

        return departamentoId;

    }

}