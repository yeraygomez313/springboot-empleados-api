package com.example.demo.consumer;

import com.example.demo.event.EmpleadoCreadoEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class EmpleadoConsumer {

    private final SimpMessagingTemplate messagingTemplate;

    public EmpleadoConsumer(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @RabbitListener(queues = "cola_empleados")
    public void recibirEmpleado(EmpleadoCreadoEvent event) {

        System.out.println("Evento recibido desde RabbitMQ: " + event.getNombre());

        messagingTemplate.convertAndSend(
                "/topic/empleados",
                event
        );
    }
}