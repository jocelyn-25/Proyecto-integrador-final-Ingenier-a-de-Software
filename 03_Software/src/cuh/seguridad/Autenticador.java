package cuh.seguridad;
import cuh.persistencia.RepositorioUsuarios;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.util.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
public class Autenticador {
    private final RepositorioUsuarios usuarios;
    public Autenticador(RepositorioUsuarios usuarios) { this.usuarios = usuarios; }
    public static String hash(char[] clave, String sal) {
        try {
            var spec = new PBEKeySpec(clave, Base64.getDecoder().decode(sal), 120_000, 256);
            var bytes = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(bytes);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) { throw new IllegalStateException(e); }
    }
    public Optional<Sesion> iniciarSesion(String id, char[] clave) {
        return usuarios.buscar(id)
                .filter(u -> MessageDigest.isEqual(u.hash().getBytes(), hash(clave, u.sal()).getBytes()))
                .map(u -> new Sesion(u.id(), u.rol()));
    }
}
