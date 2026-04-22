package com.universidad.application.usecases;
import com.universidad.application.dtos.NotificacionAppDTO;
import com.universidad.application.ports.NotificacionSenderPort;
import com.universidad.domain.entities.NotificacionApp;
import com.universidad.domain.services.NotificacionDomainService;
import com.universidad.domain.valueobjects.Destinatario;
public class EnviarNotificacionAppUseCase {
    private final NotificacionSenderPort sender;
    private final NotificacionDomainService domainService;
    public EnviarNotificacionAppUseCase(NotificacionSenderPort sender,
                                        NotificacionDomainService domainService) {
        this.sender = sender;
        this.domainService = domainService;
    }
    public void ejecutar(NotificacionAppDTO dto) {
        if (!domainService.esMensajeValido(dto.getMensaje())) {
            System.out.println("❌ Error: el mensaje no puede estar vacío.");
            return;
        }
        Destinatario destinatario = new Destinatario(
                dto.getNombreDestinatario(),
                null,
                null,
                dto.getIdDispositivo()
        );
        NotificacionApp notificacion = new NotificacionApp(
                generarCodigo("APP"),
                destinatario,
                dto.getMensaje(),
                dto.getTipoAlerta()
        );
        sender.enviar(notificacion);
    }
    private String generarCodigo(String medio) {
        return "NOT-" + medio + "-" + System.currentTimeMillis();
    }
}