package cuh.servicios;
import cuh.dominio.*;
import cuh.persistencia.RepositorioAlumnos;
import cuh.seguridad.Sesion;
import java.util.*;
public class ServicioAdministracion {
    private final RepositorioAlumnos repo;
    public ServicioAdministracion(RepositorioAlumnos repo) { this.repo = repo; }
    private Alumno alumno(Sesion s, String matricula) {
        if (s.rol() != Rol.ADMINISTRATIVO) throw new SecurityException("Acceso denegado");
        return repo.buscar(matricula).orElseThrow(() -> new NoSuchElementException("Alumno no encontrado"));
    }
    public void cambiarEstatus(Sesion s, String matricula, Estatus nuevo) {
        alumno(s, matricula).cambiarEstatus(nuevo);
        repo.guardar();
    }
    /** Registra la materia del alumno o actualiza su calificación. */
    public void registrarCalificacion(Sesion s, String matricula, String clave, Double calificacion) {
        Alumno a = alumno(s, matricula);
        if (repo.materias().stream().noneMatch(m -> m.clave().equals(clave))) throw new NoSuchElementException("Materia no encontrada");
        a.inscribir(clave, calificacion);
        repo.guardar();
    }
}
