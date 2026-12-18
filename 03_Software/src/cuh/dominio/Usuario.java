package cuh.dominio;
/** El id coincide con la matrícula o el número de empleado. */
public record Usuario(String id, String nombre, Rol rol, String sal, String hash) {}
