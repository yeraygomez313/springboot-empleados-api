package com.example.demo.service;

import com.example.demo.dto.DepartamentoRequestDTO;
import com.example.demo.dto.DepartamentoResponseDTO;
import com.example.demo.model.Departamento;
import com.example.demo.repository.DepartamentoRepository;

import org.springframework.stereotype.Service;

@Service
public class DepartamentoService {

    private final DepartamentoRepository departamentoRepository;

    public DepartamentoService(
            DepartamentoRepository departamentoRepository) {

        this.departamentoRepository = departamentoRepository;

    }

    public DepartamentoResponseDTO crearDepartamento(
            DepartamentoRequestDTO dto) {

        Departamento departamento = new Departamento();

        departamento.setNombre(dto.getNombre());

        Departamento guardado =
                departamentoRepository.save(departamento);

        return new DepartamentoResponseDTO(
                guardado.getId(),
                guardado.getNombre());

    }

}