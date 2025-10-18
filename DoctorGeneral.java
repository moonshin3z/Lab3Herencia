// Doctor general con consultas por día
public class DoctorGeneral extends TrabajadorMedico {
    private String especializacion;
    private int capacidadPacientesPorDia;
    private double tarifaConsulta;
    private int consultasRealizadas;

// Constructor
    public DoctorGeneral(int id, String nombre, String depto, int exp, double base,
                         String especializacion, int capacidadPacientesPorDia, double tarifaConsulta) {
        super(id, nombre, depto, exp, base);
        this.especializacion = especializacion;
        this.capacidadPacientesPorDia = capacidadPacientesPorDia;
        this.tarifaConsulta = tarifaConsulta;
        this.consultasRealizadas = 0;
    }

// Cuenta una consulta realizada
    public void registrarConsulta() { this.consultasRealizadas++; }
    public void setConsultasRealizadas(int n) { this.consultasRealizadas = n; }
    public double getTarifaConsulta() { return tarifaConsulta; }

    @Override
// Calcula el salario según reglas de este rol
    public double calcularSalario() {
        return getSalarioBase() + (consultasRealizadas * tarifaConsulta);
    }

    @Override
// Texto legible para imprimir
    public String toString() {
// Constructor
// Texto legible para imprimir
        return "DoctorGeneral " + super.toString() +
                String.format(" | Esp: %s | Cap/día: %d | Tarifa: Q%.2f | Consultas: %d",
                        especializacion, capacidadPacientesPorDia, tarifaConsulta, consultasRealizadas);
    }
}