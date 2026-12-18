import cuh.dominio.*;
import cuh.persistencia.*;
import cuh.seguridad.*;
import cuh.servicios.*;
import java.nio.file.*;
import java.util.*;
/** Uso: java -cp out Pruebas [antes]. Las mismas pruebas valen para ambas versiones. */
public class Pruebas {
    static int ok, fallos;
    static void prueba(String nombre, boolean condicion) {
        if (condicion) ok++; else fallos++;
        System.out.println((condicion ? "OK    " : "FALLA ") + nombre);
    }
    static boolean lanza(Class<? extends Exception> tipo, Runnable r) {
        try { r.run(); return false; } catch (Exception e) { return tipo.isInstance(e); }
    }
    public static void main(String[] args) throws Exception {
        Path tmp = Files.createTempDirectory("cuh");
        for (String n : List.of("usuarios", "alumnos", "materias", "inscripciones"))
            Files.copy(Path.of("datos", n + ".csv"), tmp.resolve(n + ".csv"));
        var repo = new RepositorioAlumnosCsv(tmp);
        ConsultaAcademica c = args.length > 0
                ? (ConsultaAcademica) Class.forName("cuh.servicios.ConsultaMonolitica").getConstructor(RepositorioAlumnos.class).newInstance(repo)
                : new ProxyConsultas(new ServicioConsultas(repo));
        var alumno = new Sesion("A001", Rol.ALUMNO);
        var admin = new Sesion("E001", Rol.ADMINISTRATIVO);
        var docente = new Sesion("D001", Rol.DOCENTE);
        var auth = new Autenticador(new RepositorioUsuariosCsv(tmp));
        prueba("CP-01 acceso válido e inválido", auth.iniciarSesion("A001", "demo123".toCharArray()).isPresent()
                && auth.iniciarSesion("A001", "otra".toCharArray()).isEmpty());
        prueba("CP-02 un alumno no ve datos de otro", lanza(SecurityException.class, () -> c.consultarPromedio(alumno, "A002")));
        prueba("CP-02b el docente no usa consultas de alumno", lanza(SecurityException.class, () -> c.consultarEstatus(docente, "A001")));
        prueba("CP-03 estatus", c.consultarEstatus(alumno, "A001") == Estatus.ACTIVO);
        prueba("CP-04 materias", c.consultarMaterias(alumno, "A001").size() == 2);
        prueba("CP-05 promedio", c.consultarPromedio(alumno, "A001").getAsDouble() == 8.5);
        prueba("CP-05b sin promedio", c.consultarPromedio(admin, "A002").isEmpty());
        prueba("CP-05c alumno inexistente", lanza(NoSuchElementException.class, () -> c.consultarEstatus(admin, "X")));
        prueba("CP-06 grupos del docente", new ServicioDocente(repo).consultarGrupos(docente).size() == 1);
        var gestion = new ServicioAdministracion(repo);
        gestion.cambiarEstatus(admin, "A002", Estatus.BAJA_TEMPORAL);
        prueba("CP-07 cambio persistente", new RepositorioAlumnosCsv(tmp).buscar("A002").get().estatus() == Estatus.BAJA_TEMPORAL);
        prueba("CP-07b rechaza calificación 11", lanza(IllegalArgumentException.class, () -> gestion.registrarCalificacion(admin, "A001", "IS01", 11.0)));
        System.out.println(ok + " correctas, " + fallos + " fallidas");
        System.exit(fallos == 0 ? 0 : 1);
    }
}
