// Clase base del personal médico
public abstract class TrabajadorMedico {
    private int idEmpleado;
    private String nombreCompleto;
    private String departamento;
    private int aniosExperiencia;
    private double salarioBase;

    public TrabajadorMedico(int idEmpleado, String nombreCompleto, String departamento, int aniosExperiencia, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombreCompleto = nombreCompleto;
        this.departamento = departamento;
        this.aniosExperiencia = aniosExperiencia;
        this.salarioBase = salarioBase;
    }

    public int getIdEmpleado() { return idEmpleado; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getDepartamento() { return departamento; }
    public int getAniosExperiencia() { return aniosExperiencia; }
    public double getSalarioBase() { return salarioBase; }

    public void setDepartamento(String departamento) { this.departamento = departamento; }
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }

    // Calcula el salario según reglas de este rol
    public abstract double calcularSalario();

    @Override
    // Texto legible para imprimir
    public String toString() {
        return String.format("[%d] %s | Depto: %s | Exp: %d años | Base: Q%.2f",
                idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
    }
}