package cuh.presentacion;
import cuh.dominio.*;
import cuh.persistencia.*;
import cuh.seguridad.*;
import cuh.servicios.*;
import java.nio.file.Path;
import java.util.*;
public class Aplicacion {
    private static final Scanner entrada = new Scanner(System.in);
    private static String pedir(String texto) { System.out.print(texto + ": "); return entrada.nextLine().trim(); }

    public static void main(String[] args) {
        Path datos = Path.of("datos");
        var repo = new RepositorioAlumnosCsv(datos);
        var sesion = new Autenticador(new RepositorioUsuariosCsv(datos))
                .iniciarSesion(pedir("Usuario"), pedir("Contraseña").toCharArray());
        if (sesion.isEmpty()) { System.out.println("Usuario o contraseña incorrectos"); return; }
        Sesion s = sesion.get();
        ConsultaAcademica consultas = new ProxyConsultas(new ServicioConsultas(repo));
        while (true) {
            System.out.println(switch (s.rol()) {
                case ALUMNO -> "\n1. Estatus  2. Materias  3. Promedio  0. Salir";
                case DOCENTE -> "\n1. Mis grupos  0. Salir";
                case ADMINISTRATIVO -> "\n1. Estatus  2. Materias  3. Promedio  4. Cambiar estatus  5. Calificar  0. Salir";
            });
            String op = pedir("Opción");
            if (op.equals("0")) return;
            try {
                if (s.rol() == Rol.DOCENTE) {
                    if (op.equals("1")) new ServicioDocente(repo).consultarGrupos(s)
                            .forEach((m, lista) -> System.out.println(m.nombre() + ": " + lista));
                    continue;
                }
                if (!List.of("1", "2", "3", "4", "5").contains(op)) continue;
                String m = s.rol() == Rol.ALUMNO ? s.id() : pedir("Matrícula");
                var admin = new ServicioAdministracion(repo);
                switch (op) {
                    case "1" -> System.out.println("Estatus: " + consultas.consultarEstatus(s, m));
                    case "2" -> {
                        var lista = consultas.consultarMaterias(s, m);
                        if (lista.isEmpty()) System.out.println("Sin materias");
                        lista.forEach(x -> System.out.println(x.clave() + " " + x.nombre() + " (" + x.periodo() + ", docente " + x.docente() + ")"));
                    }
                    case "3" -> {
                        var p = consultas.consultarPromedio(s, m);
                        System.out.println(p.isPresent() ? "Promedio: %.2f".formatted(p.getAsDouble()) : "Sin promedio");
                    }
                    case "4" -> admin.cambiarEstatus(s, m, Estatus.valueOf(pedir("Nuevo estatus " + Arrays.toString(Estatus.values()))));
                    case "5" -> admin.registrarCalificacion(s, m, pedir("Clave"), Double.valueOf(pedir("Calificación")));
                }
            } catch (IllegalArgumentException | SecurityException | NoSuchElementException e) {
                System.out.println("No se pudo completar: " + e.getMessage());
            }
        }
    }
}
