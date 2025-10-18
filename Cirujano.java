import java.util.ArrayList;
import java.util.List;

// Cirujano con horas y bono de riesgo
public class Cirujano extends TrabajadorMedico {
    private List<String> tiposOperaciones;
    private int horasCirugiaDisponibles;
    private double tarifaPorHora;
    private double bonoRiesgo;
    private int horasEjecutadas;

// Constructor
    public Cirujano(int id, String nombre, String depto, int exp, double base,
                    int horasDisponibles, double tarifaPorHora, double bonoRiesgo) {
        super(id, nombre, depto, exp, base);
        this.tiposOperaciones = new ArrayList<>();
        this.horasCirugiaDisponibles = horasDisponibles;
        this.tarifaPorHora = tarifaPorHora;
        this.bonoRiesgo = bonoRiesgo;
        this.horasEjecutadas = 0;
    }

// Agrega un tipo de operación quirúrgica
    public void agregarTipoOperacion(String tipo) { tiposOperaciones.add(tipo); }
// Suma horas ejecutadas de cirugía
    public void registrarHoras(int horas) { this.horasEjecutadas += horas; }

    @Override
// Calcula el salario según reglas de este rol
    public double calcularSalario() {
        return getSalarioBase() + (horasEjecutadas * tarifaPorHora) + bonoRiesgo;
    }

    @Override
// Texto legible para imprimir
    public String toString() {
// Constructor
// Texto legible para imprimir
        return "Cirujano " + super.toString() +
                String.format(" | Horas disp: %d | Tarifa/h: Q%.2f | Bono: Q%.2f | Horas ejec: %d",
                        horasCirugiaDisponibles, tarifaPorHora, bonoRiesgo, horasEjecutadas);
    }
}