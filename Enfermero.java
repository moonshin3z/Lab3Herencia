// Enfermero con turno y certificación
public class Enfermero extends TrabajadorMedico {
    private String turno; // "diurno" o "nocturno"
    private String nivelCertificacion;
    private double bonificacionNocturna;

    public Enfermero(int id, String nombre, String depto, int exp, double base,
                     String turno, String nivelCertificacion, double bonificacionNocturna) {
        super(id, nombre, depto, exp, base);
        this.turno = turno;
        this.nivelCertificacion = nivelCertificacion;
        this.bonificacionNocturna = bonificacionNocturna;
    }

    @Override
    public double calcularSalario() {
        double extra = "nocturno".equalsIgnoreCase(turno) ? bonificacionNocturna : 0.0;
        return getSalarioBase() + extra;
    }

    @Override
    public String toString() {
        return "Enfermero " + super.toString() +
                String.format(" | Turno: %s | Certificación: %s | Bono noct: Q%.2f",
                        turno, nivelCertificacion, bonificacionNocturna);
    }
}