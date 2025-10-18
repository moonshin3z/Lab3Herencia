// Terapeuta y sesiones
public class Terapeuta extends TrabajadorMedico {
    private String tipoTerapia;
    private int duracionPromedioSesionMin;
    private double tarifaPorSesion;
    private int sesionesRealizadas;

// Constructor
    public Terapeuta(int id, String nombre, String depto, int exp, double base,
                     String tipoTerapia, int duracionPromedioSesionMin, double tarifaPorSesion) {
        super(id, nombre, depto, exp, base);
        this.tipoTerapia = tipoTerapia;
        this.duracionPromedioSesionMin = duracionPromedioSesionMin;
        this.tarifaPorSesion = tarifaPorSesion;
        this.sesionesRealizadas = 0;
    }

// Cuenta una sesión de terapia
    public void registrarSesion() { sesionesRealizadas++; }

    @Override
// Calcula el salario según reglas de este rol
    public double calcularSalario() {
        return getSalarioBase() + (sesionesRealizadas * tarifaPorSesion);
    }

    @Override
// Texto legible para imprimir
    public String toString() {
        return "Terapeuta " + super.toString() +
                String.format(" | Tipo: %s | Duración prom: %d min | Tarifa sesión: Q%.2f | Sesiones: %d",
                        tipoTerapia, duracionPromedioSesionMin, tarifaPorSesion, sesionesRealizadas);
    }
}