package comedor;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.*;
import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;
import org.neodatis.odb.Objects;

/** Acceso a datos con NeoDatis: abre, opera, confirma y cierra. */
public class ComedorDAO {
    public static class EstudianteDB {
        String codigo, nombre, escuela;
        EstudianteDB(Estudiante e) { codigo = e.codigo(); nombre = e.nombre(); escuela = e.escuela(); }
    }
    public static class AtencionDB {
        String fecha, servicio, codigo;
        AtencionDB(Comedor.Atencion a) {
            fecha = a.fecha().toString(); servicio = a.servicio().name(); codigo = a.codigo();
        }
        Comedor.Atencion atencion() {
            return new Comedor.Atencion(LocalDate.parse(fecha), Comedor.Servicio.valueOf(servicio), codigo);
        }
    }

    private final String archivo;

    public ComedorDAO(Path carpeta) { archivo = carpeta.resolve("comedor.odb").toString(); }

    public void guardar(Object o) {
        ODB odb = ODBFactory.open(archivo);
        try { odb.store(o); } finally { odb.close(); }
    }

    public List<Estudiante> estudiantes() {
        ODB odb = ODBFactory.open(archivo);
        try {
            List<Estudiante> lista = new ArrayList<>();
            Objects<EstudianteDB> objetos = odb.getObjects(EstudianteDB.class);
            for (EstudianteDB e : objetos) lista.add(new Estudiante(e.codigo, e.nombre, e.escuela));
            return lista;
        } finally { odb.close(); }
    }

    public List<Comedor.Atencion> atenciones() {
        ODB odb = ODBFactory.open(archivo);
        try {
            List<Comedor.Atencion> lista = new ArrayList<>();
            Objects<AtencionDB> objetos = odb.getObjects(AtencionDB.class);
            for (AtencionDB a : objetos) lista.add(a.atencion());
            return lista;
        } finally { odb.close(); }
    }

    public void borrar(Comedor.Atencion buscada) {
        ODB odb = ODBFactory.open(archivo);
        try {
            Objects<AtencionDB> objetos = odb.getObjects(AtencionDB.class);
            List<AtencionDB> borrar = new ArrayList<>();
            for (AtencionDB a : objetos) if (a.atencion().equals(buscada)) borrar.add(a);
            borrar.forEach(odb::delete);
        } finally { odb.close(); }
    }
}