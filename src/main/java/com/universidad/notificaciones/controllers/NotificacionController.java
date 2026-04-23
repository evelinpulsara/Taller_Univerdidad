package com.universidad.notificaciones.controllers;

import com.universidad.notificaciones.entities.Notificacion;
import com.universidad.notificaciones.repositories.NotificacionRepository;
import com.universidad.notificaciones.services.NotificacionStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/notificaciones")
public class NotificacionController {

    @Autowired
    private NotificacionRepository repository;

    @Autowired
    private List<NotificacionStrategy> estrategias;

    @PostMapping("/enviar")
    public Notificacion procesarNotificacion(@RequestBody Notificacion notificacion) {
        notificacion.setFechaEnvio(LocalDateTime.now());
        notificacion.setEstado("PROCESANDO");

        for (NotificacionStrategy estrategia : estrategias) {
            if (estrategia.getTipoMedio().equalsIgnoreCase(notificacion.getMedio())) {
                estrategia.enviar(notificacion);
                notificacion.setEstado("ENVIADO EXITOSAMENTE");
            }
        }

        return repository.save(notificacion);
    }
}