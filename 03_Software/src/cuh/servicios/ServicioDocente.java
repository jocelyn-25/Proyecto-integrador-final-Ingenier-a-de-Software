package cuh.servicios;
import cuh.dominio.*;
import cuh.persistencia.RepositorioAlumnos;
import cuh.seguridad.Sesion;
import java.util.*;
public class ServicioDocente {
    private final RepositorioAlumnos repo;
    public ServicioDocente(RepositorioAlumnos repo) { this.repo = repo; }
    public Map<Materia, List<String>> consultarGrupos(Sesion s) {
        if (s.rol() != Rol.DOCENTE) throw new SecurityException("Acceso denegado");
        Map<Materia, List<String>> grupos = new LinkedHashMap<>();
        for (Materia m : repo.materias())
            if (m.docente().equals(s.id()))
                grupos.put(m, repo.todos().stream().filter(a -> a.inscripciones().containsKey(m.clave())).map(Alumno::matricula).toList());
        return grupos;
    }
}
