package cuh.persistencia;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
final class Csv {
    static List<String[]> leer(Path archivo) {
        try {
            return Files.readAllLines(archivo, StandardCharsets.UTF_8).stream().skip(1)
                    .filter(l -> !l.isBlank()).map(l -> l.split(",", -1)).toList();
        } catch (IOException e) { throw new UncheckedIOException("No se pudo leer " + archivo, e); }
    }
    static void escribir(Path archivo, List<String> lineas) {
        try {
            Path temporal = Files.write(archivo.resolveSibling(archivo.getFileName() + ".tmp"), lineas, StandardCharsets.UTF_8);
            Files.move(temporal, archivo, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) { throw new UncheckedIOException("No se pudo guardar " + archivo, e); }
    }
}
