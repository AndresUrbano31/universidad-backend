package com.universidad.domain.services;
import com.universidad.domain.entities.Notificacion;
import com.universidad.domain.valueobjects.EstadoNotificacion;
public class NotificacionDomainService {
    public boolean puedeReenviarse(Notificacion notificacion) {
        return notificacion.getEstado() == EstadoNotificacion.FALLIDO;
    }
    public boolean esMensajeValido(String mensaje) {
        return mensaje != null && !mensaje.trim().isEmpty();
    }
}