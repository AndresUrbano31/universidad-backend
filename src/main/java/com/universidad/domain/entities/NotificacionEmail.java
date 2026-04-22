package com.universidad.domain.entities;
import com.universidad.domain.valueobjects.Destinatario;
import com.universidad.domain.valueobjects.EstadoNotificacion;
import com.universidad.domain.valueobjects.MedioEnvio;
public class NotificacionEmail extends Notificacion {
    private String asunto;
    private String direccionCC;
    private MedioEnvio medio;
    public NotificacionEmail(String codigo, Destinatario destinatario,
                             String mensaje, String asunto, String direccionCC) {
        super(codigo, destinatario, mensaje);
        this.asunto = asunto;
        this.direccionCC = direccionCC;
        this.medio = MedioEnvio.EMAIL;
    }
    @Override
    public void enviar() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║         📧 ENVIANDO POR EMAIL            ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║ Código    : " + getCodigo());
        System.out.println("║ Para      : " + getDestinatario().getEmail());
        System.out.println("║ Asunto    : " + asunto);
        if (direccionCC != null) {
            System.out.println("║ CC        : " + direccionCC);
        }
        System.out.println("║ Mensaje   : " + getMensaje());
        System.out.println("║ Fecha     : " + getFechaEnvio());
        System.out.println("╚══════════════════════════════════════════╝");
        setEstado(EstadoNotificacion.ENVIADO);
        System.out.println("✅ Estado actualizado: " + getEstado());
        System.out.println();
    }
    public String getAsunto()      { return asunto; }
    public String getDireccionCC() { return direccionCC; }
    public MedioEnvio getMedio()   { return medio; }
}