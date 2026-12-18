package cuh.persistencia;
import cuh.dominio.*;
import java.nio.file.Path;
import java.util.Optional;
public class RepositorioUsuariosCsv implements RepositorioUsuarios {
    private final Path archivo;
    public RepositorioUsuariosCsv(Path carpeta) { archivo = carpeta.resolve("usuarios.csv"); }
    public Optional<Usuario> buscar(String id) {
        return Csv.leer(archivo).stream().filter(c -> c[0].equals(id))
                .map(c -> new Usuario(c[0], c[1], Rol.valueOf(c[2]), c[3], c[4])).findFirst();
    }
}
