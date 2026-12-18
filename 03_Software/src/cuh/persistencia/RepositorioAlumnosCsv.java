package cuh.persistencia;
import cuh.dominio.*;
import java.nio.file.Path;
import java.util.*;
public class RepositorioAlumnosCsv implements RepositorioAlumnos {
    private final Path carpeta;
    private final Map<String, Alumno> alumnos = new LinkedHashMap<>();
    private final List<Materia> materias;
    public RepositorioAlumnosCsv(Path carpeta) {
        this.carpeta = carpeta;
        for (String[] c : Csv.leer(carpeta.resolve("alumnos.csv"))) alumnos.put(c[0], new Alumno(c[0], Estatus.valueOf(c[1])));
        for (String[] c : Csv.leer(carpeta.resolve("inscripciones.csv")))
            alumnos.get(c[0]).inscribir(c[1], c[2].isEmpty() ? null : Double.valueOf(c[2]));
        materias = Csv.leer(carpeta.resolve("materias.csv")).stream().map(c -> new Materia(c[0], c[1], c[2], c[3])).toList();
    }
    public Optional<Alumno> buscar(String matricula) { return Optional.ofNullable(alumnos.get(matricula)); }
    public List<Alumno> todos() { return List.copyOf(alumnos.values()); }
    public List<Materia> materias() { return materias; }
    public void guardar() {
        List<String> a = new ArrayList<>(List.of("matricula,estatus"));
        List<String> i = new ArrayList<>(List.of("matricula,clave,calificacion"));
        for (Alumno al : alumnos.values()) {
            a.add(al.matricula() + "," + al.estatus());
            al.inscripciones().forEach((clave, cal) -> i.add(al.matricula() + "," + clave + "," + (cal == null ? "" : cal)));
        }
        Csv.escribir(carpeta.resolve("alumnos.csv"), a);
        Csv.escribir(carpeta.resolve("inscripciones.csv"), i);
    }
}
