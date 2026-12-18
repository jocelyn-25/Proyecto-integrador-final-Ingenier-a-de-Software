package cuh.servicios;
import cuh.dominio.*;
import cuh.seguridad.Sesion;
import java.util.*;
/** Patrón Proxy: verifica el permiso y delega en el objeto real. */
public class ProxyConsultas implements ConsultaAcademica {
    private final ConsultaAcademica real;
    public ProxyConsultas(ConsultaAcademica real) { this.real = real; }
    private void verificar(Sesion s, String matricula) {
        boolean permitido = s.rol() == Rol.ADMINISTRATIVO || (s.rol() == Rol.ALUMNO && s.id().equals(matricula));
        if (!permitido) throw new SecurityException("Acceso denegado");
    }
    public Estatus consultarEstatus(Sesion s, String m) { verificar(s, m); return real.consultarEstatus(s, m); }
    public List<Materia> consultarMaterias(Sesion s, String m) { verificar(s, m); return real.consultarMaterias(s, m); }
    public OptionalDouble consultarPromedio(Sesion s, String m) { verificar(s, m); return real.consultarPromedio(s, m); }
}
