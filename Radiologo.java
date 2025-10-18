import java.util.ArrayList;
import java.util.List;

// Radiólogo con equipos y estudios
public class Radiologo extends TrabajadorMedico {
    private List<String> equiposCertificados;
    private double tarifaPorEstudio;
    private int estudiosRealizados;

// Constructor
    public Radiologo(int id, String nombre, String depto, int exp, double base, double tarifaPorEstudio) {
        super(id, nombre, depto, exp, base);
        this.equiposCertificados = new ArrayList<>();
        this.tarifaPorEstudio = tarifaPorEstudio;
        this.estudiosRealizados = 0;
    }

    public void agregarEquipo(String equipo) { equiposCertificados.add(equipo); }
// Cuenta un estudio de imagen
    public void registrarEstudio() { estudiosRealizados++; }

    @Override
// Calcula el salario según reglas de este rol
    public double calcularSalario() {
        return getSalarioBase() + (estudiosRealizados * tarifaPorEstudio);
    }

    @Override
// Texto legible para imprimir
    public String toString() {
// Constructor
// Texto legible para imprimir
        return "Radiologo " + super.toString() +
                String.format(" | Equipos: %s | Tarifa estudio: Q%.2f | #Estudios: %d",
                        equiposCertificados.toString(), tarifaPorEstudio, estudiosRealizados);
    }
}