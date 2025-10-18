import java.time.LocalDateTime;

// Datos de la cita médica
public class CitaMedica {
    private int idCita;
    private String nombrePaciente;
    private TrabajadorMedico trabajadorAsignado;
    private LocalDateTime fechaHora;
    private String tipoCita; // consulta/cirugia/terapia/diagnostico
    private EstadoCita estado;

    public CitaMedica(int idCita, String nombrePaciente, TrabajadorMedico trabajadorAsignado,
                      LocalDateTime fechaHora, String tipoCita) {
        this.idCita = idCita;
        this.nombrePaciente = nombrePaciente;
        this.trabajadorAsignado = trabajadorAsignado;
        this.fechaHora = fechaHora;
        this.tipoCita = tipoCita;
        this.estado = EstadoCita.PROGRAMADA;
    }

    public int getIdCita() { return idCita; }
    public String getNombrePaciente() { return nombrePaciente; }
    public TrabajadorMedico getTrabajadorAsignado() { return trabajadorAsignado; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public String getTipoCita() { return tipoCita; }
    public EstadoCita getEstado() { return estado; }

    public void setTrabajadorAsignado(TrabajadorMedico t) { this.trabajadorAsignado = t; }
    public void setFechaHora(LocalDateTime nueva) { this.fechaHora = nueva; }
    public void setEstado(EstadoCita nuevo) { this.estado = nuevo; }

    @Override
    public String toString() {
        return String.format("Cita #%d [%s] Paciente: %s | %s | %s | Estado: %s",
                idCita, fechaHora, nombrePaciente,
                trabajadorAsignado != null ? trabajadorAsignado.getNombreCompleto() : "Sin asignar",
                tipoCita, estado);
    }
}