package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import model.Caballo;
import repository.CaballoRepository;

/**
 * UI: Interfaz Gráfica de la Carrera
 */
public class CarreraFrame extends JFrame {
    private SimuladorCarrera simulador;
    private CaballoRepository repository;
    private JPanel panelCarrera;
    private JLabel lblEstado;
    private JTextArea textResultados;
    private JButton btnIniciar, btnDetener, btnVerHistorial;
    private Timer actualizador;
    private static final int DISTANCIA_TOTAL = 1000;

    public CarreraFrame(CaballoRepository repository) {
        this.repository = repository;
        inicializarUI();
    }

    private void inicializarUI() {
        setTitle("🏇 Simulador de Carrera de Caballos 🏇");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel superior con botones
        JPanel panelBotones = crearPanelBotones();
        add(panelBotones, BorderLayout.NORTH);

        // Panel central con la carrera
        panelCarrera = new JPanel();
        panelCarrera.setLayout(new BoxLayout(panelCarrera, BoxLayout.Y_AXIS));
        panelCarrera.setBackground(new Color(200, 220, 200));
        JScrollPane scrollCarrera = new JScrollPane(panelCarrera);
        add(scrollCarrera, BorderLayout.CENTER);

        // Panel derecho con resultados
        textResultados = new JTextArea();
        textResultados.setEditable(false);
        textResultados.setFont(new Font("Monospaced", Font.PLAIN, 11));
        JScrollPane scrollResultados = new JScrollPane(textResultados);
        scrollResultados.setPreferredSize(new Dimension(250, 0));
        add(scrollResultados, BorderLayout.EAST);

        // Label de estado
        lblEstado = new JLabel("Sistema listo - Haz clic en 'Iniciar Carrera'");
        add(lblEstado, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBackground(new Color(100, 150, 200));

        btnIniciar = new JButton("▶️ Iniciar Carrera");
        btnIniciar.setFont(new Font("Arial", Font.BOLD, 12));
        btnIniciar.addActionListener(e -> iniciarCarrera());
        panel.add(btnIniciar);

        btnDetener = new JButton("⏹️ Detener");
        btnDetener.setEnabled(false);
        btnDetener.setFont(new Font("Arial", Font.BOLD, 12));
        btnDetener.addActionListener(e -> detenerCarrera());
        panel.add(btnDetener);

        btnVerHistorial = new JButton("📋 Ver Historial");
        btnVerHistorial.setFont(new Font("Arial", Font.BOLD, 12));
        btnVerHistorial.addActionListener(e -> verHistorial());
        panel.add(btnVerHistorial);

        return panel;
    }

    private void iniciarCarrera() {
        try {
            // Crear simulador
            simulador = new SimuladorCarrera(DISTANCIA_TOTAL, repository);

            // Agregar caballos con nombre y velocidad aleatoria
            String[] nombresCaracas = {"Rayo", "Fuego", "Tornado", "Relámpago", "Velocidad",
                                       "Trueno", "Viento", "Destino"};
            for (int i = 0; i < 5; i++) {
                int velocidad = 3 + (int)(Math.random() * 7); // velocidad 3-9
                simulador.agregarCaballo(nombresCaracas[i], velocidad);
            }

            // Iniciar carrera
            simulador.iniciarCarrera();

            // Actualizar UI cada 200ms
            if (actualizador != null) {
                actualizador.cancel();
            }
            actualizador = new Timer();
            actualizador.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    SwingUtilities.invokeLater(() -> actualizarUI());
                }
            }, 0, 200);

            btnIniciar.setEnabled(false);
            btnDetener.setEnabled(true);
            lblEstado.setText("🏇 CARRERA EN CURSO...");
            panelCarrera.removeAll();
            textResultados.setText("Carrera iniciada...\n\n");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void detenerCarrera() {
        if (actualizador != null) {
            actualizador.cancel();
        }
        btnIniciar.setEnabled(true);
        btnDetener.setEnabled(false);
        lblEstado.setText("Carrera detenida");
    }

    private void actualizarUI() {
        panelCarrera.removeAll();

        List<Caballo> caballos = simulador.obtenerCaballos();
        for (Caballo caballo : caballos) {
            JPanel fila = crearFilaCaballo(caballo);
            panelCarrera.add(fila);
        }

        panelCarrera.add(Box.createVerticalGlue());
        panelCarrera.revalidate();
        panelCarrera.repaint();

        // Actualizar resultados
        actualizarResultados();

        // Si la carrera terminó
        if (simulador.isCarreraTerminada()) {
            detenerCarrera();
            lblEstado.setText("✓ CARRERA FINALIZADA");

            // Esperar a que terminen los threads
            new Thread(() -> {
                simulador.esperarFinCarrera();
                SwingUtilities.invokeLater(() -> {
                    mostrarResultadosFinales();
                });
            }).start();
        }
    }

    private JPanel crearFilaCaballo(Caballo caballo) {
        JPanel fila = new JPanel(new BorderLayout(10, 0));
        fila.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        fila.setBackground(new Color(240, 240, 240));

        // Nombre y velocidad
        JLabel nombre = new JLabel(String.format("🐴 %-15s (V: %d)", caballo.getNombre(), caballo.getVelocidad()));
        nombre.setFont(new Font("Arial", Font.BOLD, 12));
        fila.add(nombre, BorderLayout.WEST);

        // Barra de progreso
        JProgressBar progreso = new JProgressBar(0, 100);
        progreso.setValue(simulador.getPorcentajeCarrera(caballo));
        progreso.setStringPainted(true);
        progreso.setString(simulador.getPorcentajeCarrera(caballo) + "%");
        progreso.setPreferredSize(new Dimension(400, 25));
        fila.add(progreso, BorderLayout.CENTER);

        // Distancia y posición
        String info;
        if (caballo.isTermino()) {
            info = String.format("✓ %dº en %dms", caballo.getPosicion(), caballo.getTiempoLlegada());
        } else {
            info = String.format("%dm / %dm", caballo.getDistanciaRecorrida(), DISTANCIA_TOTAL);
        }
        JLabel distancia = new JLabel(info);
        distancia.setFont(new Font("Arial", Font.BOLD, 11));
        fila.add(distancia, BorderLayout.EAST);

        return fila;
    }

    private void actualizarResultados() {
        textResultados.setText("📊 ESTADO DE CARRERA\n");
        textResultados.append("═════════════════════\n\n");

        List<Caballo> caballos = simulador.obtenerCaballos();
        for (Caballo c : caballos) {
            if (c.isTermino()) {
                textResultados.append(String.format("✓ %d. %s\n   Tiempo: %dms\n   V: %d\n\n",
                        c.getPosicion(), c.getNombre(), c.getTiempoLlegada(), c.getVelocidad()));
            }
        }
    }

    private void mostrarResultadosFinales() {
        try {
            textResultados.setText("");
            List<String> resultados = repository.obtenerResultadosCarrera(simulador.getCarreraId());
            textResultados.append("🏆 RESULTADOS FINALES\n");
            textResultados.append("════════════════════\n\n");
            for (String resultado : resultados) {
                textResultados.append(resultado + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void verHistorial() {
        try {
            List<String> carreras = repository.obtenerUltimasCarreras(10);
            StringBuilder historial = new StringBuilder("Últimas 10 Carreras:\n\n");
            for (String carrera : carreras) {
                historial.append(carrera).append("\n");
            }
            JOptionPane.showMessageDialog(this, historial.toString(), "Historial de Carreras",
                                        JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void cerrar() {
        if (actualizador != null) {
            actualizador.cancel();
        }
        repository.cerrar();
        dispose();
    }
}
