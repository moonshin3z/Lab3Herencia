import java.time.LocalDateTime;

// Registro de cambios de fecha/hora de una cita
public class Reagendamiento {
    private int idReagendamiento;
    private LocalDateTime fechaHoraAnterior;
    private LocalDateTime fechaHoraNueva;
    private String motivo;
    private LocalDateTime fechaRegistro;

    public Reagendamiento(int idReagendamiento, LocalDateTime anterior, LocalDateTime nueva, String motivo) {
        this.idReagendamiento = idReagendamiento;
        this.fechaHoraAnterior = anterior;
        this.fechaHoraNueva = nueva;
        this.motivo = motivo;
        this.fechaRegistro = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format("#%d: %s -> %s | Motivo: %s | Registrado: %s",
                idReagendamiento, fechaHoraAnterior, fechaHoraNueva, motivo, fechaRegistro);
    }
}