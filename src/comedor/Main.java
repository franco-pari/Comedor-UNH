package comedor;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    private static String pedir(String texto) {
        System.out.print(texto + ": ");
        return in.nextLine().trim();
    }

    private static Comedor.Servicio pedirServicio() {
        int n = Integer.parseInt(pedir("Servicio (1 Desayuno, 2 Almuerzo, 3 Cena)"));
        return Comedor.Servicio.values()[n - 1];
    }

    public static void main(String[] args) throws IOException {
        Comedor c = new Comedor(Path.of("datos"));
        while (true) {
            System.out.println("""
                === COMEDOR UNIVERSITARIO ===
                1. Registrar estudiante    
                2. Buscar por código
                3. Listar estudiantes      
                4. Ingresar a la cola
                5. Atender siguiente       
                6. Deshacer última atención
                7. Reporte del día         
                0. Salir""");
            try {
                switch (pedir("Opción")) {
                    case "1" -> System.out.println(c.registrar(new Estudiante(
                        pedir("Código"), pedir("Nombre"), pedir("Escuela")))
                        ? "Registrado" : "El código ya existe");
                    case "2" -> {
                        Estudiante e = c.buscar(pedir("Código"));
                        System.out.println(e == null ? "No encontrado" : e);
                    }
                    case "3" -> c.listar().forEach(System.out::println);
                    case "4" -> System.out.println(c.hacerCola(pedir("Código")));
                    case "5" -> System.out.println(c.atender(LocalDate.now(), pedirServicio()));
                    case "6" -> System.out.println(c.deshacer());
                    case "7" -> {
                        for (var s : Comedor.Servicio.values())
                            System.out.println(s + ": " + c.total(LocalDate.now(), s));
                    }
                    case "0" -> { return; }
                    default -> System.out.println("Opción no válida");
                }
            } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException ex) {
                System.out.println("Entrada no válida");
            }
        }
    }
}