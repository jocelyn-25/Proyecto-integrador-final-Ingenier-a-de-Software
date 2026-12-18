package cuh.servicios;
import cuh.dominio.*;
import cuh.persistencia.RepositorioAlumnos;
import cuh.seguridad.Sesion;
import java.util.*;
/** Versión ANTERIOR: mezcla permisos, búsqueda y cálculo en cada método. */
public class ConsultaMonolitica implements ConsultaAcademica {
    private final RepositorioAlumnos repo;
    public ConsultaMonolitica(RepositorioAlumnos repo) { this.repo = repo; }
    public Estatus consultarEstatus(Sesion s, String m) {
        if (!(s.rol() == Rol.ADMINISTRATIVO || (s.rol() == Rol.ALUMNO && s.id().equals(m)))) throw new SecurityException("Acceso denegado");
        Alumno a = repo.buscar(m).orElseThrow(() -> new NoSuchElementException("Alumno no encontrado"));
        return a.estatus();
    }
    public List<Materia> consultarMaterias(Sesion s, String m) {
        if (!(s.rol() == Rol.ADMINISTRATIVO || (s.rol() == Rol.ALUMNO && s.id().equals(m)))) throw new SecurityException("Acceso denegado");
        Alumno a = repo.buscar(m).orElseThrow(() -> new NoSuchElementException("Alumno no encontrado"));
        List<Materia> r = new ArrayList<>();
        for (Materia x : repo.materias()) if (a.inscripciones().containsKey(x.clave())) r.add(x);
        return r;
    }
    public OptionalDouble consultarPromedio(Sesion s, String m) {
        if (!(s.rol() == Rol.ADMINISTRATIVO || (s.rol() == Rol.ALUMNO && s.id().equals(m)))) throw new SecurityException("Acceso denegado");
        Alumno a = repo.buscar(m).orElseThrow(() -> new NoSuchElementException("Alumno no encontrado"));
        double suma = 0; int n = 0;
        for (Double c : a.inscripciones().values()) if (c != null) { suma += c; n++; }
        return n == 0 ? OptionalDouble.empty() : OptionalDouble.of(suma / n);
    }
}
