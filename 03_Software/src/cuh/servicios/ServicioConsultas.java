package cuh.servicios;
import cuh.dominio.*;
import cuh.persistencia.RepositorioAlumnos;
import cuh.seguridad.Sesion;
import java.util.*;
/** Obtiene la información. No decide permisos. */
public class ServicioConsultas implements ConsultaAcademica {
    private final RepositorioAlumnos repo;
    public ServicioConsultas(RepositorioAlumnos repo) { this.repo = repo; }
    private Alumno alumno(String matricula) {
        return repo.buscar(matricula).orElseThrow(() -> new NoSuchElementException("Alumno no encontrado"));
    }
    public Estatus consultarEstatus(Sesion s, String m) { return alumno(m).estatus(); }
    public List<Materia> consultarMaterias(Sesion s, String m) {
        var claves = alumno(m).inscripciones().keySet();
        return repo.materias().stream().filter(x -> claves.contains(x.clave())).toList();
    }
    public OptionalDouble consultarPromedio(Sesion s, String m) { return alumno(m).calcularPromedio(); }
}
