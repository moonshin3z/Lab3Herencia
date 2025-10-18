import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

// Gestor principal del hospital: maneja personal, citas y reagendamientos
public class ManagerHospital {
    // Colección de trabajadores médicos registrados en el sistema
    private List<TrabajadorMedico> trabajadores;
    // Lista de todas las citas programadas
    private List<CitaMedica> citas;
    // Historial de cambios (reagendamientos) realizados sobre citas
    private List<Reagendamiento> historialReagendamientos;
    // Contadores simples para generar IDs de citas y reagendamientos
    private int contadorCitas = 1;
    private int contadorReag = 1;

    // Inicializa las colecciones y contadores
    public ManagerHospital() {
        this.trabajadores = new ArrayList<>();
        this.citas = new ArrayList<>();
        this.historialReagendamientos = new ArrayList<>();
    }

    // Añade un trabajador al sistema
    public void contratar(TrabajadorMedico t) {
        trabajadores.add(t);
    }

    // Imprime en consola el personal registrado (útil para reportes rápidos)
    public void listarPersonal() {
        trabajadores.forEach(System.out::println);
    }

    // Devuelve la lista interna de trabajadores (para uso programático)
    public List<TrabajadorMedico> getTrabajadores() { return trabajadores; }

    // Selección básica "inteligente" del trabajador más disponible según tipo y fecha
    public TrabajadorMedico asignacionInteligente(String tipo, LocalDateTime fechaHora) {
        List<TrabajadorMedico> candidatos = new ArrayList<>();
        for (TrabajadorMedico t : trabajadores) {
            boolean coincide = (tipo.equalsIgnoreCase("doctor") && t instanceof DoctorGeneral) ||
                    (tipo.equalsIgnoreCase("cirujano") && t instanceof Cirujano) ||
                    (tipo.equalsIgnoreCase("enfermero") && t instanceof Enfermero) ||
                    (tipo.equalsIgnoreCase("radiologo") && t instanceof Radiologo) ||
                    (tipo.equalsIgnoreCase("farmaceutico") && t instanceof Farmaceutico) ||
                    (tipo.equalsIgnoreCase("terapeuta") && t instanceof Terapeuta);
            // Solo añadir candidatos que además estén disponibles en la fecha solicitada
            if (coincide && estaDisponible(t, fechaHora)) {
                candidatos.add(t);
            }
        }
        if (candidatos.isEmpty()) return null;
        // Ordena por carga en el día (menos citas ese día = preferido)
        candidatos.sort(Comparator.comparingInt(t -> cargaEnDia(t, fechaHora.toLocalDate().toString())));
        return candidatos.get(0);
    }

    // Cuenta cuántas citas activas tiene un trabajador en un día específico (formato ISO)
    private int cargaEnDia(TrabajadorMedico t, String diaISO) {
        int c = 0;
        for (CitaMedica cm : citas) {
            if (cm.getTrabajadorAsignado() != null
                    && cm.getTrabajadorAsignado().equals(t)
                    && cm.getFechaHora().toLocalDate().toString().equals(diaISO)
                    && cm.getEstado() != EstadoCita.CANCELADA) c++;
        }
        return c;
    }

    // Comprueba si un trabajador está disponible en una fecha/hora concreta (considera 1 hora por cita)
    public boolean estaDisponible(TrabajadorMedico t, LocalDateTime fechaHora) {
        for (CitaMedica cm : citas) {
            if (cm.getTrabajadorAsignado() != null && cm.getTrabajadorAsignado().equals(t)) {
                LocalDateTime ini = cm.getFechaHora();
                LocalDateTime fin = cm.getFechaHora().plusHours(1);
                // Si la nueva fecha cae dentro de una cita existente (no cancelada), no está disponible
                if (!fechaHora.isBefore(ini) && fechaHora.isBefore(fin) && cm.getEstado() != EstadoCita.CANCELADA) {
                    return false;
                }
            }
        }
        return true;
    }

    // Programa una cita: determina tipo de trabajador necesario, asigna y guarda la cita
    public CitaMedica programarCita(String paciente, String tipoCita, LocalDateTime fechaHora) {
        String tipoTrabajador = switch (tipoCita.toLowerCase()) {
            case "consulta", "consulta general" -> "doctor";
            case "cirugia" -> "cirujano";
            case "terapia" -> "terapeuta";
            case "diagnostico" -> "radiologo";
            default -> "doctor";
        };
        TrabajadorMedico asignado = asignacionInteligente(tipoTrabajador, fechaHora);
        CitaMedica c = new CitaMedica(contadorCitas++, paciente, asignado, fechaHora, tipoCita);
        citas.add(c);
        System.out.println("[NOTIFICACIÓN] Cita programada: " + c);
        return c;
    }

    // Detecta conflictos de horario para la cita proporcionada frente a las existentes
    public boolean detectarConflictos(CitaMedica c) {
        for (CitaMedica otra : citas) {
            if (otra == c) continue;
            if (c.getTrabajadorAsignado() != null && otra.getTrabajadorAsignado() != null
                    && c.getTrabajadorAsignado().equals(otra.getTrabajadorAsignado())) {
                LocalDateTime ini = otra.getFechaHora();
                LocalDateTime fin = otra.getFechaHora().plusHours(1);
                if (!c.getFechaHora().isBefore(ini) && c.getFechaHora().isBefore(fin)
                        && otra.getEstado() != EstadoCita.CANCELADA) {
                    return true;
                }
            }
        }
        return false;
    }

    // Reagendado automático: busca la siguiente hora disponible (o día siguiente si es necesario)
    public void reagendarAutomatico(CitaMedica c, String motivo) {
        LocalDateTime propuesta = c.getFechaHora().plusHours(1);
        int intentos = 0;
        // Se crea una cita temporal para probar conflictos sin modificar la original
        while (detectarConflictos(new CitaMedica(-1, c.getNombrePaciente(), c.getTrabajadorAsignado(), propuesta, c.getTipoCita()))) {
            propuesta = propuesta.plusHours(1);
            intentos++;
            if (intentos > 8) {
                // Si no hay hueco en el mismo día, pasar al día siguiente y reiniciar intentos
                propuesta = c.getFechaHora().plusDays(1);
                intentos = 0;
            }
        }
        Reagendamiento r = new Reagendamiento(contadorReag++, c.getFechaHora(), propuesta, motivo);
        historialReagendamientos.add(r);
        c.setFechaHora(propuesta);
        c.setEstado(EstadoCita.REAGENDADA);
        System.out.println("[NOTIFICACIÓN] Cita reagendada #" + c.getIdCita() + " -> " + propuesta);
    }

    // Calcula la nómina total por departamento sumando el salario calculado de cada trabajador
    public double reporteNominaPorDepartamento(String departamento) {
        double total = 0;
        for (TrabajadorMedico t : trabajadores) {
            if (t.getDepartamento().equalsIgnoreCase(departamento)) {
                total += t.calcularSalario();
            }
        }
        System.out.printf("Nómina depto %s: Q%.2f%n", departamento, total);
        return total;
    }

    // Analiza utilización: porcentaje relativo de citas por trabajador respecto al máximo
    public Map<String, Double> analisisUtilizacion() {
        Map<String, Long> porTrabajador = citas.stream()
                .filter(c -> c.getEstado() != EstadoCita.CANCELADA)
                .collect(Collectors.groupingBy(c -> c.getTrabajadorAsignado() != null ? c.getTrabajadorAsignado().getNombreCompleto() : "Sin asignar",
                        Collectors.counting()));
        Map<String, Double> resultado = new LinkedHashMap<>();
        long max = porTrabajador.values().stream().mapToLong(Long::longValue).max().orElse(1);
        for (var e : porTrabajador.entrySet()) {
            // Devuelve un porcentaje relativo (0-100) respecto al trabajador con más citas
            resultado.put(e.getKey(), (e.getValue() * 100.0) / max);
        }
        return resultado;
    }

    // Imprime un reporte simple del personal
    public void reportePersonal() {
        System.out.println("=== PERSONAL ===");
        listarPersonal();
    }

    // Devuelve la lista de citas filtradas por estado (programada, reagendada, cancelada, etc.)
    public List<CitaMedica> reporteCitasPorEstado(EstadoCita estado) {
        return citas.stream().filter(c -> c.getEstado() == estado).collect(Collectors.toList());
    }

    // Calcula la nómina total de todos los trabajadores
    public double nominaTotal() {
        double total = 0;
        for (TrabajadorMedico t : trabajadores) total += t.calcularSalario();
        System.out.printf("Nómina TOTAL: Q%.2f%n", total);
        return total;
    }

    // Muestra en consola el historial de reagendamientos realizados
    public void mostrarHistorialReagendamientos() {
        System.out.println("=== HISTORIAL DE REAGENDAMIENTOS ===");
        historialReagendamientos.forEach(System.out::println);
    }

    // Acceso a la lista de citas (para pruebas o consultas externas)
    public List<CitaMedica> getCitas() { return citas; }
}