package cuh.servicios;
import cuh.dominio.*;
import cuh.seguridad.Sesion;
import java.util.*;
public interface ConsultaAcademica {
    Estatus consultarEstatus(Sesion s, String matricula);
    List<Materia> consultarMaterias(Sesion s, String matricula);
    OptionalDouble consultarPromedio(Sesion s, String matricula);
}
