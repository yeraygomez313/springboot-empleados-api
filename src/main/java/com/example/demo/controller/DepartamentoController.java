package com.example.demo.controller;

import com.example.demo.dto.DepartamentoRequestDTO;
import com.example.demo.dto.DepartamentoResponseDTO;
import com.example.demo.model.Departamento;
import com.example.demo.repository.DepartamentoRepository;
import com.example.demo.service.DepartamentoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DepartamentoController {

    private final DepartamentoRepository departamentoRepository;
    private final DepartamentoService departamentoService;

    public DepartamentoController(
            DepartamentoRepository departamentoRepository,
            DepartamentoService departamentoService) {

        this.departamentoRepository = departamentoRepository;
        this.departamentoService = departamentoService;

    }

    @GetMapping("/departamentos")
    public List<Departamento> obtenerTodos() {

        return departamentoRepository.findAll();

    }

    @PostMapping("/departamentos")
    public DepartamentoResponseDTO crearDepartamento(
            @Valid @RequestBody DepartamentoRequestDTO dto) {

        return departamentoService.crearDepartamento(dto);

    }

}