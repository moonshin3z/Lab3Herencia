import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ManagerHospital manager = new ManagerHospital();
        seed(manager);

        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n=== Sistema Integral de Gestión Hospitalaria ===");
            System.out.println("1. Listar personal");
            System.out.println("2. Programar cita");
            System.out.println("3. Reagendar automáticamente una cita");
            System.out.println("4. Reporte nómina por departamento");
            System.out.println("5. Analisis de utilización del personal");
            System.out.println("6. Reporte de citas por estado");
            System.out.println("7. Ver historial de reagendamientos");
            System.out.println("8. Nómina total");
            System.out.println("9. Listar todas las citas");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                opcion = -1;
            }
            switch (opcion) {
                case 1 -> manager.reportePersonal();
                case 2 -> programarCitaUI(sc, manager);
                case 3 -> reagendarUI(sc, manager);
                case 4 -> {
                    System.out.print("Departamento: ");
                    String d = sc.nextLine();
                    manager.reporteNominaPorDepartamento(d);
                }
                case 5 -> {
                    Map<String, Double> util = manager.analisisUtilizacion();
                    System.out.println("=== UTILIZACIÓN (relativa %) ===");
                    for (var e : util.entrySet()) {
                        System.out.printf("%s -> %.1f%%%n", e.getKey(), e.getValue());
                    }
                }
                case 6 -> {
                    System.out.print("Estado (PROGRAMADA, CONFIRMADA, EN_PROGRESO, COMPLETADA, CANCELADA, REAGENDADA): ");
                    String est = sc.nextLine().trim().toUpperCase();
                    try {
                        EstadoCita estado = EstadoCita.valueOf(est);
                        List<CitaMedica> lista = manager.reporteCitasPorEstado(estado);
                        lista.forEach(System.out::println);
                    } catch (Exception e) {
                        System.out.println("Estado inválido.");
                    }
                }
                case 7 -> manager.mostrarHistorialReagendamientos();
                case 8 -> manager.nominaTotal();
                case 9 -> manager.getCitas().forEach(System.out::println);
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private static void programarCitaUI(Scanner sc, ManagerHospital manager) {
        System.out.print("Nombre del paciente: ");
        String paciente = sc.nextLine();
        System.out.print("Tipo de cita (consulta, cirugia, terapia, diagnostico): ");
        String tipo = sc.nextLine();
        System.out.print("Fecha y hora (YYYY-MM-DD HH:MM): ");
        String fecha = sc.nextLine();
        try {
            LocalDateTime f = LocalDateTime.parse(fecha, FMT);
            CitaMedica c = manager.programarCita(paciente, tipo, f);
            System.out.println("Cita creada: " + c);
        } catch (Exception e) {
            System.out.println("Formato de fecha inválido.");
        }
    }

    private static void reagendarUI(Scanner sc, ManagerHospital manager) {
        System.out.print("ID de la cita a reagendar: ");
        int id = Integer.parseInt(sc.nextLine());
        CitaMedica objetivo = null;
        for (CitaMedica c : manager.getCitas()) {
            if (c.getIdCita() == id) { objetivo = c; break; }
        }
        if (objetivo == null) {
            System.out.println("No existe la cita.");
            return;
        }
        System.out.print("Motivo: ");
        String motivo = sc.nextLine();
        manager.reagendarAutomatico(objetivo, motivo);
    }

    private static void seed(ManagerHospital m) {
        // 15+ trabajadores
        m.contratar(new DoctorGeneral(1, "Ana Gómez", "Medicina General", 8, 8000, "Clínica", 25, 150));
        m.contratar(new DoctorGeneral(2, "Luis Pérez", "Medicina General", 5, 7200, "Clínica", 20, 130));
        m.contratar(new Cirujano(3, "María López", "Cirugía", 10, 12000, 30, 500, 2000));
        m.contratar(new Cirujano(4, "Carlos Ruiz", "Cirugía", 7, 11000, 25, 450, 1500));
        m.contratar(new Enfermero(5, "Sofía Díaz", "Enfermería", 6, 5000, "nocturno", "Nivel II", 800));
        m.contratar(new Enfermero(6, "Jorge Martínez", "Enfermería", 4, 4500, "diurno", "Nivel I", 800));
        m.contratar(new Radiologo(7, "Elena Torres", "Diagnóstico", 9, 9000, 300));
        m.contratar(new Radiologo(8, "Miguel Castro", "Diagnóstico", 3, 7000, 250));
        m.contratar(new Farmaceutico(9, "Paola Herrera", "Farmacia", 6, 6500, 80, true, 20));
        m.contratar(new Farmaceutico(10, "Raúl Morales", "Farmacia", 2, 6000, 60, false, 15));
        m.contratar(new Terapeuta(11, "Diana Rivas", "Terapia", 5, 6200, "Física", 45, 180));
        m.contratar(new Terapeuta(12, "Andrés Soto", "Terapia", 3, 5800, "Ocupacional", 50, 160));
        m.contratar(new DoctorGeneral(13, "Valeria Navas", "Medicina General", 4, 7000, "Familiar", 18, 120));
        m.contratar(new Enfermero(14, "Ricardo León", "Enfermería", 8, 5200, "nocturno", "Nivel III", 900));
        m.contratar(new Cirujano(15, "Karen Méndez", "Cirugía", 12, 12500, 35, 520, 2200));

        // Citas iniciales
        m.programarCita("Juan Alvarez", "consulta", LocalDateTime.now().plusHours(2));
        m.programarCita("Marta López", "diagnostico", LocalDateTime.now().plusHours(2));
        m.programarCita("Pedro García", "cirugia", LocalDateTime.now().plusDays(1).withHour(9).withMinute(0));
        m.programarCita("Lucía Pérez", "terapia", LocalDateTime.now().plusHours(3));
    }
}