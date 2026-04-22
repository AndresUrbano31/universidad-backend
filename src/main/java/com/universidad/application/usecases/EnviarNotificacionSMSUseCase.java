package com.universidad.application.usecases;
import com.universidad.application.dtos.NotificacionSMSDTO;
import com.universidad.application.ports.NotificacionSenderPort;
import com.universidad.domain.entities.NotificacionSMS;
import com.universidad.domain.services.NotificacionDomainService;
import com.universidad.domain.valueobjects.Destinatario;
public class EnviarNotificacionSMSUseCase {
    private final NotificacionSenderPort sender;
    private final NotificacionDomainService domainService;
    public EnviarNotificacionSMSUseCase(NotificacionSenderPort sender,
                                        NotificacionDomainService domainService) {
        this.sender = sender;
        this.domainService = domainService;
    }
    public void ejecutar(NotificacionSMSDTO dto) {
        if (!domainService.esMensajeValido(dto.getMensaje())) {
            System.out.println("❌ Error: el mensaje no puede estar vacío.");
            return;
        }
        Destinatario destinatario = new Destinatario(
                dto.getNombreDestinatario(),
                null,
                dto.getTelefonoDestinatario(),
                null
        );
        NotificacionSMS notificacion = new NotificacionSMS(
                generarCodigo("SMS"),
                destinatario,
                dto.getMensaje(),
                dto.getOperadora()
        );
        sender.enviar(notificacion);
    }
    private String generarCodigo(String medio) {
        return "NOT-" + medio + "-" + System.currentTimeMillis();
    }
}