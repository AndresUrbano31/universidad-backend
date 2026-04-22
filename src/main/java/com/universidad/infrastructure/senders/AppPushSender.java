package com.universidad.infrastructure.senders;
import com.universidad.application.ports.NotificacionSenderPort;
import com.universidad.domain.entities.Notificacion;
public class AppPushSender implements NotificacionSenderPort {
    @Override
    public void enviar(Notificacion notificacion) {
        notificacion.enviar();
    }
}