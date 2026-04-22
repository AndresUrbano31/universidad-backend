package com.universidad.domain.entities;
import com.universidad.domain.valueobjects.Destinatario;
import com.universidad.domain.valueobjects.EstadoNotificacion;
import com.universidad.domain.valueobjects.MedioEnvio;
public class NotificacionApp extends Notificacion {
    private String tipoAlerta;
    private MedioEnvio medio;
    public NotificacionApp(String codigo, Destinatario destinatario,
                           String mensaje, String tipoAlerta) {
        super(codigo, destinatario, mensaje);
        this.tipoAlerta = tipoAlerta;
        this.medio = MedioEnvio.APP_MOVIL;
    }
    @Override
    public void enviar() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║      🔔 ENVIANDO POR APP MÓVIL           ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║ Código      : " + getCodigo());
        System.out.println("║ Dispositivo : " + getDestinatario().getIdDispositivo());
        System.out.println("║ Tipo Alerta : " + tipoAlerta);
        System.out.println("║ Mensaje     : " + getMensaje());
        System.out.println("║ Fecha       : " + getFechaEnvio());
        System.out.println("╚══════════════════════════════════════════╝");
        setEstado(EstadoNotificacion.ENVIADO);
        System.out.println("✅ Estado actualizado: " + getEstado());
        System.out.println();
    }
    public String getTipoAlerta() { return tipoAlerta; }
    public MedioEnvio getMedio()  { return medio; }
}