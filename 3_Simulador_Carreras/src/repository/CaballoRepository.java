package repository;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import model.Caballo;

/**
 * REPOSITORY: Persistencia de resultados en SQLite
 */
public class CaballoRepository {
    private Connection connection;
    private static final String DATABASE_URL = "jdbc:sqlite:carreras.db";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public CaballoRepository() throws Exception {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(DATABASE_URL);
            crearTablas();
        } catch (ClassNotFoundException e) {
            throw new Exception("Driver SQLite no encontrado: " + e.getMessage());
        } catch (SQLException e) {
            throw new Exception("Error al conectar con la BD: " + e.getMessage());
        }
    }

    private void crearTablas() throws SQLException {
        String sqlCarreras = "CREATE TABLE IF NOT EXISTS carreras (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "fecha_carrera TEXT NOT NULL," +
                "distancia_total INTEGER NOT NULL)";

        String sqlResultados = "CREATE TABLE IF NOT EXISTS resultados (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "carrera_id INTEGER NOT NULL," +
                "nombre_caballo TEXT NOT NULL," +
                "velocidad INTEGER NOT NULL," +
                "posicion INTEGER NOT NULL," +
                "tiempo_llegada INTEGER NOT NULL," +
                "FOREIGN KEY (carrera_id) REFERENCES carreras(id))";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sqlCarreras);
            stmt.execute(sqlResultados);
        }
    }

    public int crearCarrera(LocalDateTime fecha, int distancia) throws Exception {
        String sql = "INSERT INTO carreras (fecha_carrera, distancia_total) VALUES (?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, fecha.format(formatter));
            pstmt.setInt(2, distancia);
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new Exception("Error al crear carrera: " + e.getMessage());
        }
        return -1;
    }

    public void guardarResultado(int carreraId, Caballo caballo) throws Exception {
        String sql = "INSERT INTO resultados (carrera_id, nombre_caballo, velocidad, posicion, tiempo_llegada) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, carreraId);
            pstmt.setString(2, caballo.getNombre());
            pstmt.setInt(3, caballo.getVelocidad());
            pstmt.setInt(4, caballo.getPosicion());
            pstmt.setLong(5, caballo.getTiempoLlegada());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al guardar resultado: " + e.getMessage());
        }
    }

    public List<String> obtenerUltimasCarreras(int limite) throws Exception {
        List<String> carreras = new ArrayList<>();
        String sql = "SELECT id, fecha_carrera FROM carreras ORDER BY id DESC LIMIT ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, limite);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String info = String.format("[ID: %d] %s", rs.getInt("id"), rs.getString("fecha_carrera"));
                carreras.add(info);
            }
        } catch (SQLException e) {
            throw new Exception("Error al obtener carreras: " + e.getMessage());
        }
        return carreras;
    }

    public List<String> obtenerResultadosCarrera(int carreraId) throws Exception {
        List<String> resultados = new ArrayList<>();
        String sql = "SELECT posicion, nombre_caballo, velocidad, tiempo_llegada FROM resultados WHERE carrera_id = ? ORDER BY posicion";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, carreraId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String resultado = String.format("🏇 %d. %s (V: %d) - Tiempo: %dms",
                        rs.getInt("posicion"),
                        rs.getString("nombre_caballo"),
                        rs.getInt("velocidad"),
                        rs.getLong("tiempo_llegada"));
                resultados.add(resultado);
            }
        } catch (SQLException e) {
            throw new Exception("Error al obtener resultados: " + e.getMessage());
        }
        return resultados;
    }

    public void cerrar() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
