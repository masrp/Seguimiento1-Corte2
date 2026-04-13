package ui;

import javax.swing.*;
import repository.CaballoRepository;

/**
 * MAIN: Clase principal del simulador
 */
public class SimuladorMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                CaballoRepository repository = new CaballoRepository();
                CarreraFrame frame = new CarreraFrame(repository);

                Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                    frame.cerrar();
                }));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        });
    }
}
