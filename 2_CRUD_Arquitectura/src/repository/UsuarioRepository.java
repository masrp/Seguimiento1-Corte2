import java.util.List;

/**
 * REPOSITORY INTERFACE: Contrato para operaciones de datos
 * Principio SOLID: Dependency Inversion - Depender de abstracciones
 */
public interface UsuarioRepository {
    void crear(Usuario usuario) throws Exception;
    Usuario obtenerPorId(int id) throws Exception;
    List<Usuario> obtenerTodos() throws Exception;
    void actualizar(Usuario usuario) throws Exception;
    void eliminar(int id) throws Exception;
    void cerrar();
}
