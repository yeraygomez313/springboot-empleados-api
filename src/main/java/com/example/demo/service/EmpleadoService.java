package com.example.demo.service;

import com.example.demo.dto.EmpleadoDTO;
import com.example.demo.dto.EmpleadoRequestDTO;
import com.example.demo.dto.EmpleadoResponseDTO;
import com.example.demo.event.EmpleadoCreadoEvent;
import com.example.demo.model.Empleado;
import com.example.demo.repository.EmpleadoRepository;
import com.example.demo.repository.DepartamentoRepository;
import com.example.demo.exception.DepartamentoNoEncontradoException;
import com.example.demo.exception.EmpleadoNoEncontradoException;
import com.example.demo.model.Departamento;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final DepartamentoRepository departamentoRepository;
    private final SimpMessagingTemplate messagingTemplate;
    private final RabbitTemplate rabbitTemplate;

    public static final String COLA_EMPLEADOS = "cola_empleados";

    public EmpleadoService(
            EmpleadoRepository empleadoRepository,
            DepartamentoRepository departamentoRepository,
            SimpMessagingTemplate messagingTemplate,
            RabbitTemplate rabbitTemplate) {

        this.empleadoRepository = empleadoRepository;
        this.departamentoRepository = departamentoRepository;
        this.messagingTemplate = messagingTemplate;
        this.rabbitTemplate = rabbitTemplate;
    }

    // =========================
    // CREATE EMPLEADO
    // =========================
    public EmpleadoResponseDTO crearEmpleado(EmpleadoRequestDTO dto) {

        Empleado empleado = new Empleado();
        empleado.setNombre(dto.getNombre());
        empleado.setCorreo(dto.getCorreo());

        if (dto.getDepartamentoId() != null) {
            Departamento departamento =
                    departamentoRepository.findById(dto.getDepartamentoId())
                            .orElseThrow(() -> new DepartamentoNoEncontradoException(
                                    "Departamento no encontrado"));

            empleado.setDepartamento(departamento);
        }

        Empleado guardado = empleadoRepository.save(empleado);

        // WebSocket
        messagingTemplate.convertAndSend(
                "/topic/empleados",
                "Nuevo empleado creado: " + guardado.getNombre()
        );

        // RabbitMQ
        EmpleadoCreadoEvent event = new EmpleadoCreadoEvent(guardado.getId(), guardado.getNombre(), guardado.getCorreo());

        rabbitTemplate.convertAndSend(COLA_EMPLEADOS, event);

        return new EmpleadoResponseDTO(guardado.getId(), guardado.getNombre(), guardado.getCorreo());
    }

    public List<Empleado> obtenerTodos() {
        return empleadoRepository.findAll();
    }

    public Page<EmpleadoDTO> obtenerTodosDTO(Pageable pageable) {
        return empleadoRepository.findAll(pageable)
                .map(this::convertirADTO);
    }

    public Empleado obtenerPorId(Long id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new EmpleadoNoEncontradoException("Empleado no encontrado"));
    }

    public List<EmpleadoDTO> obtenerPorNombreContaining(String nombre) {
        return empleadoRepository.findByNombreContaining(nombre)
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    public boolean borrarEmpleado(Long id) {
        if (empleadoRepository.existsById(id)) {
            empleadoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Empleado actualizarEmpleado(Long id, Empleado empleadoActualizado) {
        return empleadoRepository.findById(id).map(empleado -> {
            empleado.setNombre(empleadoActualizado.getNombre());
            empleado.setCorreo(empleadoActualizado.getCorreo());
            return empleadoRepository.save(empleado);
        }).orElse(null);
    }

    private EmpleadoDTO convertirADTO(Empleado empleado) {

        String nombreDepartamento = null;

        if (empleado.getDepartamento() != null) {
            nombreDepartamento = empleado.getDepartamento().getNombre();
        }

        return new EmpleadoDTO(
                empleado.getId(),
                empleado.getNombre(),
                empleado.getCorreo(),
                nombreDepartamento
        );
    }

    public String guardarFoto(Long id, MultipartFile file) {

        try {
            Empleado empleado = empleadoRepository.findById(id)
                    .orElseThrow(() -> new EmpleadoNoEncontradoException("Empleado no encontrado"));

            Path carpetaUploads = Paths.get("uploads");

            if (!Files.exists(carpetaUploads)) {
                Files.createDirectories(carpetaUploads);
            }

            String nombreArchivo = id + "_" + file.getOriginalFilename();

            Path rutaArchivo = carpetaUploads.resolve(nombreArchivo);

            Files.copy(file.getInputStream(), rutaArchivo, StandardCopyOption.REPLACE_EXISTING);

            empleado.setFoto(nombreArchivo);
            empleadoRepository.save(empleado);

            return "Foto subida correctamente";

        } catch (Exception e) {
            throw new RuntimeException("Error al guardar la foto");
        }
    }

    public byte[] obtenerFoto(Long id) {

        try {
            Empleado empleado = empleadoRepository.findById(id)
                    .orElseThrow(() -> new EmpleadoNoEncontradoException("Empleado no encontrado"));

            Path ruta = Paths.get("uploads").resolve(empleado.getFoto());

            return Files.readAllBytes(ruta);

        } catch (Exception e) {
            throw new RuntimeException("Error al obtener la foto");
        }
    }
}