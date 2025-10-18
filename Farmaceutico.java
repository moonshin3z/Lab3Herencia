// Farmacéutico y sus prescripciones
public class Farmaceutico extends TrabajadorMedico {
    private int limitePrescripcionesDia;
    private boolean licenciaSustanciasControladas;
    private int prescripcionesRealizadas;
    private double comisionPorPrescripcion;

// Constructor
    public Farmaceutico(int id, String nombre, String depto, int exp, double base,
                        int limitePrescripcionesDia, boolean licenciaSustanciasControladas,
                        double comisionPorPrescripcion) {
        super(id, nombre, depto, exp, base);
        this.limitePrescripcionesDia = limitePrescripcionesDia;
        this.licenciaSustanciasControladas = licenciaSustanciasControladas;
        this.comisionPorPrescripcion = comisionPorPrescripcion;
        this.prescripcionesRealizadas = 0;
    }

    public void registrarPrescripcion() { prescripcionesRealizadas++; }

    @Override
// Calcula el salario según reglas de este rol
    public double calcularSalario() {
        return getSalarioBase() + (prescripcionesRealizadas * comisionPorPrescripcion);
    }

    @Override
// Texto legible para imprimir
    public String toString() {
        return "Farmaceutico " + super.toString() +
                String.format(" | Límite/día: %d | Licencia controladas: %s | Com/Presc: Q%.2f | Hechas: %d",
                        limitePrescripcionesDia, licenciaSustanciasControladas ? "Sí" : "No",
                        comisionPorPrescripcion, prescripcionesRealizadas);
    }
}