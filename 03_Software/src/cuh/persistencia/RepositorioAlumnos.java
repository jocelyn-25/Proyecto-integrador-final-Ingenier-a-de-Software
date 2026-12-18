package cuh.persistencia;
import cuh.dominio.*;
import java.util.*;
public interface RepositorioAlumnos {
    Optional<Alumno> buscar(String matricula);
    List<Alumno> todos();
    List<Materia> materias();
    void guardar();
}
