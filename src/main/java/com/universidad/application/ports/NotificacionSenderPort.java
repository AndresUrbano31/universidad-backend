package com.universidad.application.ports;
import com.universidad.domain.entities.Notificacion;
public interface NotificacionSenderPort {
    void enviar(Notificacion notificacion);
}