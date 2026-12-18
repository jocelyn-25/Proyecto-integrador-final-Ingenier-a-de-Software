package cuh.dominio;
import java.util.*;
public class Alumno {
    private final String matricula;
    private Estatus estatus;
    private final Map<String, Double> inscripciones = new LinkedHashMap<>();
    public Alumno(String matricula, Estatus estatus) { this.matricula = matricula; this.estatus = estatus; }
    public String matricula() { return matricula; }
    public Estatus estatus() { return estatus; }
    public void cambiarEstatus(Estatus nuevo) { estatus = Objects.requireNonNull(nuevo); }
    public Map<String, Double> inscripciones() { return Collections.unmodifiableMap(inscripciones); }
    public void inscribir(String clave, Double calificacion) {
        if (calificacion != null && !(calificacion >= 0 && calificacion <= 10))
            throw new IllegalArgumentException("La calificación debe estar entre 0 y 10");
        inscripciones.put(clave, calificacion);
    }
    public OptionalDouble calcularPromedio() {
        return inscripciones.values().stream().filter(Objects::nonNull).mapToDouble(Double::doubleValue).average();
    }
}
