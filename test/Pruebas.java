import comedor.*;
import java.nio.file.*;
import java.time.LocalDate;

public class Pruebas {
    static int fallos = 0;
    static void probar(String nombre, boolean ok) {
        System.out.println((ok ? "OK    " : "FALLA ") + nombre);
        if (!ok) fallos++;
    }
    public static void main(String[] args) throws Exception {
        Path dir = Files.createTempDirectory("comedor");
        Comedor c = new Comedor(dir);
        var hoy = LocalDate.now();
        var s = Comedor.Servicio.ALMUERZO;
        var e = new Estudiante("001", "Ana", "Sistemas");
        probar("registra estudiante", c.registrar(e));
        probar("rechaza código repetido", !c.registrar(e));
        probar("no encola desconocidos", c.hacerCola("999").contains("no registrado"));
        c.hacerCola("001");
        probar("atiende", c.atender(hoy, s).startsWith("Atendido"));
        c.hacerCola("001");
        probar("evita doble ración", c.atender(hoy, s).startsWith("RECHAZADO"));
        probar("persiste en NeoDatis", new Comedor(dir).total(hoy, s) == 1);
        c.deshacer();
        probar("deshace atención", c.total(hoy, s) == 0);
        Cola<Integer> q = new Cola<>();
        q.encolar(1); q.encolar(2);
        probar("cola es FIFO", q.desencolar() == 1);
        Pila<Integer> p = new Pila<>();
        p.apilar(1); p.apilar(2);
        probar("pila es LIFO", p.desapilar() == 2);
        System.out.println("Fallos: " + fallos);
        if (fallos > 0) System.exit(1);
    }
}
