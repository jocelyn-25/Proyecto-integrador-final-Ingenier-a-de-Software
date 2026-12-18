package cuh.persistencia;
import cuh.dominio.Usuario;
import java.util.Optional;
public interface RepositorioUsuarios { Optional<Usuario> buscar(String id); }
