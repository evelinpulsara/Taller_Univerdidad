package com.universidad.notificaciones.services;

import com.universidad.notificaciones.entities.Notificacion;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificacionStrategy {

    @Override
    public void enviar(Notificacion n) {
        System.out.println("LOGIC: Conectando al servidor SMTP...");
        System.out.println("Enviando EMAIL a " + n.getDestinatario() + ": " + n.getMensaje());
    }

    @Override
    public String getTipoMedio() {
        return "EMAIL"; 
    }
}