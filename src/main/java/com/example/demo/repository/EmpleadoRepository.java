package com.example.demo.repository;

import com.example.demo.model.Empleado;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    List<Empleado> findByNombre(String nombre);
    List<Empleado> findByNombreContaining(String nombre);
    List<Empleado> findByNombreStartingWith(String nombre);
    List<Empleado> findByNombreEndingWith(String nombre);
    List<Empleado> findByNombreAndCorreo(String nombre, String correo);
    List<Empleado> findByDepartamentoId(Long id);
    Page<Empleado> findByNombreContaining(String nombre, Pageable pageable);

}