import javax.swing.*;

/**
 * MAIN: Clase principal que orquesta la aplicación
 * Implementa inyección de dependencias
 */
public class CRUDMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Inyección de dependencias
                UsuarioRepository repository = new UsuarioRepositoryImpl();
                UsuarioService service = new UsuarioService(repository);

                // Crear interfaz
                UsuarioFrame frame = new UsuarioFrame(service);
                frame.setVisible(true);

                // Cerrar recursos al cerrar la ventana
                Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                    frame.cerrar();
                }));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al iniciar la aplicación: " + e.getMessage(),
                                            "Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        });
    }
}
