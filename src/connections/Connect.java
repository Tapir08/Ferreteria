package connections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {

    private static final String URL = "jdbc:mysql://localhost:3306/produccion";
    private static final String USER = "root";
    private static final String PASS = "admin";

    // Método para obtener conexión
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args) {
        // try-with-resources asegura que se cierre la conexión automáticamente
        try (Connection conn = Connect.getConnection()) {
            if (conn != null) {
                System.out.println("Conexion correcta a MySQL");
            }
        } catch (SQLException e) {
            System.err.println("Error de conexion: " + e.getMessage());
        }
    }
}
