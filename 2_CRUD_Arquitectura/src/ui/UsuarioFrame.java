import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

/**
 * UI: Interfaz Gráfica con Swing
 * Principio SOLID: Single Responsibility - Solo contiene la interfaz
 * Arquitectura de capas: Separa presentación de lógica
 */
public class UsuarioFrame extends JFrame {
    private UsuarioService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField tfNombre, tfEmail, tfTelefono, tfId;
    private JButton btnCrear, btnActualizar, btnEliminar, btnLimpiar, btnRefrescar;
    private JLabel lblEstado;

    public UsuarioFrame(UsuarioService service) {
        this.service = service;
        inicializarUI();
        cargarDatos();
    }

    private void inicializarUI() {
        setTitle("CRUD Usuario - Arquitectura de Capas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel de entrada
        JPanel panelEntrada = crearPanelEntrada();
        add(panelEntrada, BorderLayout.NORTH);

        // Panel central con tabla
        JPanel panelCentral = crearPanelTabla();
        add(panelCentral, BorderLayout.CENTER);

        // Panel de botones
        JPanel panelBotones = crearPanelBotones();
        add(panelBotones, BorderLayout.SOUTH);

        // Barra de estado
        lblEstado = new JLabel("Sistema listo");
        add(lblEstado, BorderLayout.PAGE_END);
    }

    private JPanel crearPanelEntrada() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Ingrese Datos del Usuario"));
        panel.setBackground(new Color(240, 240, 240));

        panel.add(new JLabel("ID (para editar):"));
        tfId = new JTextField();
        panel.add(tfId);

        panel.add(new JLabel("Nombre:"));
        tfNombre = new JTextField();
        panel.add(tfNombre);

        panel.add(new JLabel("Email:"));
        tfEmail = new JTextField();
        panel.add(tfEmail);

        panel.add(new JLabel("Teléfono:"));
        tfTelefono = new JTextField();
        panel.add(tfTelefono);

        return panel;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Usuarios Registrados"));

        // Crear tabla
        String[] columnas = {"ID", "Nombre", "Email", "Teléfono"};
        tableModel = new DefaultTableModel(columnas, 0);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    tfId.setText(tableModel.getValueAt(row, 0).toString());
                    tfNombre.setText(tableModel.getValueAt(row, 1).toString());
                    tfEmail.setText(tableModel.getValueAt(row, 2).toString());
                    tfTelefono.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane);

        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBackground(new Color(220, 220, 220));

        btnCrear = new JButton("➕ Crear");
        btnCrear.addActionListener(e -> crearUsuario());
        panel.add(btnCrear);

        btnActualizar = new JButton("✏️ Actualizar");
        btnActualizar.addActionListener(e -> actualizarUsuario());
        panel.add(btnActualizar);

        btnEliminar = new JButton("🗑️ Eliminar");
        btnEliminar.addActionListener(e -> eliminarUsuario());
        panel.add(btnEliminar);

        btnLimpiar = new JButton("🔄 Limpiar");
        btnLimpiar.addActionListener(e -> limpiarCampos());
        panel.add(btnLimpiar);

        btnRefrescar = new JButton("🔃 Refrescar");
        btnRefrescar.addActionListener(e -> cargarDatos());
        panel.add(btnRefrescar);

        return panel;
    }

    private void crearUsuario() {
        try {
            String nombre = tfNombre.getText();
            String email = tfEmail.getText();
            String telefono = tfTelefono.getText();

            service.crearUsuario(nombre, email, telefono);
            mostrarMensaje("✓ Usuario creado exitosamente", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarDatos();
        } catch (Exception e) {
            mostrarMensaje("❌ Error: " + e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarUsuario() {
        try {
            int id = Integer.parseInt(tfId.getText());
            String nombre = tfNombre.getText();
            String email = tfEmail.getText();
            String telefono = tfTelefono.getText();

            service.actualizarUsuario(id, nombre, email, telefono);
            mostrarMensaje("✓ Usuario actualizado exitosamente", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarMensaje("❌ Error: Seleccione un usuario", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            mostrarMensaje("❌ Error: " + e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarUsuario() {
        try {
            int id = Integer.parseInt(tfId.getText());
            int opcion = JOptionPane.showConfirmDialog(this, "¿Desea eliminar este usuario?", 
                                                      "Confirmación", JOptionPane.YES_NO_OPTION);
            if (opcion == JOptionPane.YES_OPTION) {
                service.eliminarUsuario(id);
                mostrarMensaje("✓ Usuario eliminado exitosamente", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarDatos();
            }
        } catch (NumberFormatException e) {
            mostrarMensaje("❌ Error: Seleccione un usuario", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            mostrarMensaje("❌ Error: " + e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarDatos() {
        try {
            tableModel.setRowCount(0);
            List<Usuario> usuarios = service.listarUsuarios();
            for (Usuario usuario : usuarios) {
                tableModel.addRow(new Object[]{
                    usuario.getId(),
                    usuario.getNombre(),
                    usuario.getEmail(),
                    usuario.getTelefono()
                });
            }
            lblEstado.setText("Total de usuarios: " + usuarios.size());
        } catch (Exception e) {
            mostrarMensaje("❌ Error al cargar datos: " + e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        tfId.setText("");
        tfNombre.setText("");
        tfEmail.setText("");
        tfTelefono.setText("");
        table.clearSelection();
    }

    private void mostrarMensaje(String mensaje, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, "Información", tipo);
    }

    public void cerrar() {
        service.cerrar();
        dispose();
    }
}
