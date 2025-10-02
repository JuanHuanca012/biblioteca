// Archivo: ConexionDB.java
package biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionDB {
    private static final String URL = "jdbc:sqlite:biblioteca.db";

    /**
     * Establece la conexión con la base de datos SQLite.
     * @return el objeto Connection.
     */
    public static Connection conectar() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos: " + e.getMessage());
        }
        return conn;
    }

    /**
     * Crea la tabla 'libros' si no existe.
     */
    public static void inicializarBaseDeDatos() {
        // SQL para crear la tabla de libros
        String sql = "CREATE TABLE IF NOT EXISTS libros ("
                   + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                   + "titulo TEXT NOT NULL,"
                   + "autor TEXT NOT NULL,"
                   + "prestado INTEGER NOT NULL DEFAULT 0" // 0 para no prestado, 1 para prestado
                   + ");";
        
        try (Connection conn = conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql); // Ejecuta la sentencia
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla: " + e.getMessage());
        }
    }
}