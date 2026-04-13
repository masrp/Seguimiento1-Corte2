import java.util.List;

/**
 * SERVICE: Lógica de negocio
 * Principio SOLID: Single Responsibility - Solo contiene reglas de negocio
 * Principio SOLID: Open/Closed - Abierto para extensión, cerrado para modificación
 */
public class UsuarioService {
    private UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void crearUsuario(String nombre, String email, String telefono) throws Exception {
        // Validar datos
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("El email es inválido");
        }
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        }

        Usuario usuario = new Usuario(nombre, email, telefono);
        repository.crear(usuario);
    }

    public Usuario obtenerUsuario(int id) throws Exception {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repository.obtenerPorId(id);
    }

    public List<Usuario> listarUsuarios() throws Exception {
        return repository.obtenerTodos();
    }

    public void actualizarUsuario(int id, String nombre, String email, String telefono) throws Exception {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("El email es inválido");
        }

        Usuario usuario = new Usuario(id, nombre, email, telefono);
        repository.actualizar(usuario);
    }

    public void eliminarUsuario(int id) throws Exception {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        repository.eliminar(id);
    }

    public void cerrar() {
        repository.cerrar();
    }
}
