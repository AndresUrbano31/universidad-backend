package com.universidad.domain.entities;
import com.universidad.domain.valueobjects.Destinatario;
import com.universidad.domain.valueobjects.EstadoNotificacion;
import com.universidad.domain.valueobjects.MedioEnvio;
public class NotificacionSMS extends Notificacion {
    private String operadora;
    private MedioEnvio medio;
    public NotificacionSMS(String codigo, Destinatario destinatario,
                           String mensaje, String operadora) {
        super(codigo, destinatario, mensaje);
        this.operadora = operadora;
        this.medio = MedioEnvio.SMS;
    }
    @Override
    public void enviar() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║         📱 ENVIANDO POR SMS              ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║ Código    : " + getCodigo());
        System.out.println("║ Teléfono  : " + getDestinatario().getTelefono());
        System.out.println("║ Operadora : " + operadora);
        System.out.println("║ Mensaje   : " + getMensaje());
        System.out.println("║ Fecha     : " + getFechaEnvio());
        System.out.println("╚══════════════════════════════════════════╝");
        setEstado(EstadoNotificacion.ENVIADO);
        System.out.println("✅ Estado actualizado: " + getEstado());
        System.out.println();
    }
    public String getOperadora()  { return operadora; }
    public MedioEnvio getMedio()  { return medio; }
}