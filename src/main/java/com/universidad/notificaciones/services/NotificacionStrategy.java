package com.universidad.notificaciones.services;

import com.universidad.notificaciones.entities.Notificacion;

public interface NotificacionStrategy {
    void enviar(Notificacion notificacion);
    
    String getTipoMedio();
}