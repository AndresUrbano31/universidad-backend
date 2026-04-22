package com.universidad;
import com.universidad.application.usecases.EnviarNotificacionEmailUseCase;
import com.universidad.application.usecases.EnviarNotificacionSMSUseCase;
import com.universidad.application.usecases.EnviarNotificacionAppUseCase;
import com.universidad.application.dtos.NotificacionEmailDTO;
import com.universidad.application.dtos.NotificacionSMSDTO;
import com.universidad.application.dtos.NotificacionAppDTO;
import com.universidad.infrastructure.senders.EmailSender;
import com.universidad.infrastructure.senders.SMSSender;
import com.universidad.infrastructure.senders.AppPushSender;
import com.universidad.domain.services.NotificacionDomainService;
import com.universidad.domain.valueobjects.TipoSituacion;
public class Main {
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE NOTIFICACIONES — UNIVERSIDAD             ║");
        System.out.println("║     Aplicando: DDD + Polimorfismo                       ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
        NotificacionDomainService domainService = new NotificacionDomainService();
        EmailSender    emailSender    = new EmailSender();
        SMSSender      smsSender      = new SMSSender();
        AppPushSender  appPushSender  = new AppPushSender();
        EnviarNotificacionEmailUseCase emailUseCase =
                new EnviarNotificacionEmailUseCase(emailSender, domainService);
        EnviarNotificacionSMSUseCase smsUseCase =
                new EnviarNotificacionSMSUseCase(smsSender, domainService);
        EnviarNotificacionAppUseCase appUseCase =
                new EnviarNotificacionAppUseCase(appPushSender, domainService);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  SITUACIÓN 1: PUBLICACIÓN DE CALIFICACIONES");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println();
        emailUseCase.ejecutar(new NotificacionEmailDTO(
                "Juan Pérez",
                "juan.perez@universidad.edu.co",
                "Calificaciones Disponibles — Semestre 2024-2",
                "coordinacion@universidad.edu.co",
                "Estimado Juan Pérez, sus calificaciones del semestre 2024-2 " +
                        "ya están disponibles en el portal académico.",
                TipoSituacion.PUBLICACION_CALIFICACIONES
        ));
        smsUseCase.ejecutar(new NotificacionSMSDTO(
                "Juan Pérez",
                "3001234567",
                "Claro",
                "Tus calificaciones del semestre 2024-2 ya están disponibles. " +
                        "Ingresa al portal académico.",
                TipoSituacion.PUBLICACION_CALIFICACIONES
        ));
        appUseCase.ejecutar(new NotificacionAppDTO(
                "Juan Pérez",
                "fX3kP9mQ2rL8vN1wZqA5",
                "INFO",
                "📊 Tus calificaciones ya están publicadas. ¡Revísalas!",
                TipoSituacion.PUBLICACION_CALIFICACIONES
        ));
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  SITUACIÓN 2: RECORDATORIO DE PAGO DE MATRÍCULA");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println();
        emailUseCase.ejecutar(new NotificacionEmailDTO(
                "María López",
                "maria.lopez@universidad.edu.co",
                "⚠️ Recordatorio: Pago de Matrícula vence el 31 de Enero",
                null,
                "Estimada María López, le recordamos que el plazo para el pago " +
                        "de matrícula del semestre 2025-1 vence el 31 de enero de 2025.",
                TipoSituacion.RECORDATORIO_PAGO_MATRICULA
        ));
        smsUseCase.ejecutar(new NotificacionSMSDTO(
                "María López",
                "3109876543",
                "Movistar",
                "URGENTE: El pago de tu matrícula vence el 31/01. " +
                        "Evita recargos. Universidad.",
                TipoSituacion.RECORDATORIO_PAGO_MATRICULA
        ));
        appUseCase.ejecutar(new NotificacionAppDTO(
                "María López",
                "aB2cD3eF4gH5iJ6kL7mN",
                "URGENTE",
                "💰 Tu matrícula vence el 31 de enero. ¡Paga a tiempo!",
                TipoSituacion.RECORDATORIO_PAGO_MATRICULA
        ));
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  SITUACIÓN 3: AVISO DE CANCELACIÓN DE CLASE");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println();
        emailUseCase.ejecutar(new NotificacionEmailDTO(
                "Carlos Ruiz",
                "carlos.ruiz@universidad.edu.co",
                "Cancelación de Clase — Ingeniería de Software — Martes 21 Enero",
                null,
                "Estimado Carlos Ruiz, le informamos que la clase de Ingeniería " +
                        "de Software del martes 21 de enero ha sido cancelada. " +
                        "Se reprogramará próximamente.",
                TipoSituacion.AVISO_CANCELACION_CLASE
        ));
        smsUseCase.ejecutar(new NotificacionSMSDTO(
                "Carlos Ruiz",
                "3157894561",
                "Tigo",
                "La clase de Ing. Software del martes 21/01 fue CANCELADA. " +
                        "Se reprogramará. Universidad.",
                TipoSituacion.AVISO_CANCELACION_CLASE
        ));
        appUseCase.ejecutar(new NotificacionAppDTO(
                "Carlos Ruiz",
                "nO8pQ9rS0tU1vW2xY3zA",
                "ALERTA",
                "🚫 Clase cancelada: Ing. Software — Martes 21/01. Se reprogramará.",
                TipoSituacion.AVISO_CANCELACION_CLASE
        ));
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  SITUACIÓN 4: CONFIRMACIÓN DE INSCRIPCIÓN A EVENTO");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println();
        emailUseCase.ejecutar(new NotificacionEmailDTO(
                "Ana Gómez",
                "ana.gomez@universidad.edu.co",
                "✅ Inscripción Confirmada — Congreso de Innovación Tecnológica 2025",
                "eventos@universidad.edu.co",
                "Estimada Ana Gómez, su inscripción al Congreso de Innovación " +
                        "Tecnológica 2025 ha sido confirmada. El evento se realizará " +
                        "el 15 de febrero en el Auditorio Principal.",
                TipoSituacion.CONFIRMACION_INSCRIPCION_EVENTO
        ));
        smsUseCase.ejecutar(new NotificacionSMSDTO(
                "Ana Gómez",
                "3204567890",
                "Claro",
                "¡Inscripción confirmada! Congreso Innovación Tecnológica 2025 — " +
                        "15 Feb, Auditorio Principal. Universidad.",
                TipoSituacion.CONFIRMACION_INSCRIPCION_EVENTO
        ));
        appUseCase.ejecutar(new NotificacionAppDTO(
                "Ana Gómez",
                "bC4dE5fG6hI7jK8lM9nO",
                "INFO",
                "🎉 ¡Inscripción confirmada! Congreso Innov. Tec. 2025 — 15 Feb.",
                TipoSituacion.CONFIRMACION_INSCRIPCION_EVENTO
        ));
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  PRUEBA DE REGLA DE NEGOCIO: MENSAJE VACÍO");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println();
        System.out.println("Intentando enviar SMS con mensaje vacío...");
        smsUseCase.ejecutar(new NotificacionSMSDTO(
                "Pedro Silva",
                "3001112233",
                "Movistar",
                "   ",
                TipoSituacion.AVISO_CANCELACION_CLASE
        ));
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║   Sistema ejecutado correctamente.                      ║");
        System.out.println("║   4 situaciones × 3 medios = 12 notificaciones          ║");
        System.out.println("║   Polimorfismo aplicado: mismo enviar(), 3 formas        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
}