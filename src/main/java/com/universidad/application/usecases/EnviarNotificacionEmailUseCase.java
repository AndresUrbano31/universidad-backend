package com.universidad.application.usecases;
import com.universidad.application.dtos.NotificacionEmailDTO;
import com.universidad.application.ports.NotificacionSenderPort;
import com.universidad.domain.entities.NotificacionEmail;
import com.universidad.domain.services.NotificacionDomainService;
import com.universidad.domain.valueobjects.Destinatario;
public class EnviarNotificacionEmailUseCase {
    private final NotificacionSenderPort sender;
    private final NotificacionDomainService domainService;
    public EnviarNotificacionEmailUseCase(NotificacionSenderPort sender,
                                          NotificacionDomainService domainService) {
        this.sender = sender;
        this.domainService = domainService;
    }
    public void ejecutar(NotificacionEmailDTO dto) {
        if (!domainService.esMensajeValido(dto.getMensaje())) {
            System.out.println("❌ Error: el mensaje no puede estar vacío.");
            return;
        }
        Destinatario destinatario = new Destinatario(
                dto.getNombreDestinatario(),
                dto.getEmailDestinatario(),
                null,
                null
        );
        NotificacionEmail notificacion = new NotificacionEmail(
                generarCodigo("EMAIL"),
                destinatario,
                dto.getMensaje(),
                dto.getAsunto(),
                dto.getDireccionCC()
        );
        sender.enviar(notificacion);
    }
    private String generarCodigo(String medio) {
        return "NOT-" + medio + "-" + System.currentTimeMillis();
    }
}