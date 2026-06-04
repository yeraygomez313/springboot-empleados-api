package com.example.demo.dto;

public class EmpleadoDTO {

    private Long id;

    private String nombre;

    private String correo;

    private String nombreDepartamento;

    public EmpleadoDTO() {
    }

    public EmpleadoDTO(Long id, String nombre, String correo, String nombreDepartamento) {

        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.nombreDepartamento = nombreDepartamento;

    }

    public Long getId() {

        return id;

    }

    public String getNombre() {

        return nombre;

    }

    public String getCorreo() {

        return correo;

    }

    public String getNombreDepartamento() {

        return nombreDepartamento;

    }

}