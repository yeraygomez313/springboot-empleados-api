package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.EmpleadoDTO;
import com.example.demo.dto.EmpleadoRequestDTO;
import com.example.demo.dto.EmpleadoResponseDTO;
import com.example.demo.model.Empleado;
import com.example.demo.service.EmpleadoService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.MediaType;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping("/empleados")
    public ApiResponse<Page<EmpleadoDTO>> obtenerTodos(@ParameterObject Pageable pageable) {

        return new ApiResponse<>(
                empleadoService.obtenerTodosDTO(pageable),
                "Listado de empleados"
        );
    }

    @GetMapping("/empleados/{id}")
    public ApiResponse<Empleado> obtenerPorId(@PathVariable Long id) {

        return new ApiResponse<>(
                empleadoService.obtenerPorId(id),
                "Empleado encontrado"
        );
    }

    @GetMapping(value = "/empleados/{id}/foto", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> obtenerFoto(@PathVariable Long id) {

        return ResponseEntity.ok(empleadoService.obtenerFoto(id));
    }

    @PostMapping("/empleados")
    public ApiResponse<EmpleadoResponseDTO> crearEmpleado(@Valid @RequestBody EmpleadoRequestDTO dto) {

        return new ApiResponse<>(
                empleadoService.crearEmpleado(dto),
                "Empleado creado correctamente"
        );
    }

    @PostMapping(
        value = "/empleados/{id}/foto",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String> subirFoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        return ResponseEntity.ok(
                empleadoService.guardarFoto(id, file));
    }

    @PutMapping("/empleados/{id}")
    public Empleado actualizarEmpleado(@PathVariable Long id, @RequestBody Empleado empleado) {
        return empleadoService.actualizarEmpleado(id, empleado);
    }

    @DeleteMapping("/empleados/{id}")
    public void borrarEmpleado(@PathVariable Long id) {
        empleadoService.borrarEmpleado(id);
    }
}