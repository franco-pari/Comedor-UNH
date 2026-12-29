package comedor;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

/** Lógica del comedor; la persistencia está en ComedorDAO. */
public class Comedor {
    public enum Servicio { DESAYUNO, ALMUERZO, CENA }
    public record Atencion(LocalDate fecha, Servicio servicio, String codigo) {}

    private final ComedorDAO dao;
    private final Map<String, Estudiante> estudiantes = new LinkedHashMap<>();
    private final Set<Atencion> atenciones = new LinkedHashSet<>();
    private final Cola<String> cola = new Cola<>();
    private final Pila<Atencion> historial = new Pila<>();

    public Comedor(Path carpeta) throws IOException {
        Files.createDirectories(carpeta);
        dao = new ComedorDAO(carpeta);
        for (Estudiante e : dao.estudiantes()) estudiantes.put(e.codigo(), e);
        atenciones.addAll(dao.atenciones());
    }

    public boolean registrar(Estudiante e) {
        if (estudiantes.putIfAbsent(e.codigo(), e) != null) return false;
        dao.guardar(new ComedorDAO.EstudianteDB(e));
        return true;
    }

    public Estudiante buscar(String codigo) { return estudiantes.get(codigo); }

    public Collection<Estudiante> listar() { return estudiantes.values(); }

    public String hacerCola(String codigo) {
        if (buscar(codigo) == null) return "Estudiante no registrado";
        if (cola.contiene(codigo)) return "Ya está en la cola";
        cola.encolar(codigo);
        return "En cola";
    }

    public String atender(LocalDate fecha, Servicio s) {
        String codigo = cola.desencolar();
        if (codigo == null) return "La cola está vacía";
        Atencion a = new Atencion(fecha, s, codigo);
        if (!atenciones.add(a)) return "RECHAZADO: ya recibió " + s + " hoy";
        historial.apilar(a);
        dao.guardar(new ComedorDAO.AtencionDB(a));
        return "Atendido: " + buscar(codigo).nombre();
    }

    public String deshacer() {
        Atencion a = historial.desapilar();
        if (a == null) return "Nada que deshacer";
        atenciones.remove(a);
        dao.borrar(a);
        return "Se anuló la atención de " + a.codigo();
    }

    public long total(LocalDate fecha, Servicio s) {
        return atenciones.stream()
            .filter(a -> a.fecha().equals(fecha) && a.servicio() == s).count();
    }
}