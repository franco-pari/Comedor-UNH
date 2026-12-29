package comedor;

public record Estudiante(String codigo, String nombre, String escuela) {
    public Estudiante {
        codigo = limpiar(codigo);
        nombre = limpiar(nombre);
        escuela = limpiar(escuela);
    }
    private static String limpiar(String s) {
        if (s.isBlank())
            throw new IllegalArgumentException("Dato vacío");
        return s.trim();
    }
}