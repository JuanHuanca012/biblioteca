// Archivo: gestionBiblioteca.java (modificado)
package biblioteca;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class gestionBiblioteca {

    // El constructor ahora se asegura de que la tabla en la BD exista.
    public gestionBiblioteca() {
        ConexionDB.inicializarBaseDeDatos();
    }

    // Cambiamos el método para que inserte en la BD
    public void agregarLibro(String titulo, String autor) {
        String sql = "INSERT INTO libros(titulo, autor, prestado) VALUES(?, ?, 0)"; // Por defecto, no está prestado (0)

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al agregar el libro: " + e.getMessage());
        }
    }

    // Lee todos los libros desde la BD
    public List<Libro> getLibros() {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM libros";

        try (Connection conn = ConexionDB.conectar();
             Statement stmt  = conn.createStatement();
             ResultSet rs    = stmt.executeQuery(sql)){
            
            while (rs.next()) {
                Libro libro = new Libro(rs.getString("titulo"), rs.getString("autor"));
                if (rs.getInt("prestado") == 1) {
                    libro.prestar();
                }
                libros.add(libro);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar los libros: " + e.getMessage());
        }
        return libros;
    }

    // Busca un libro en la BD
    public List<Libro> buscarLibro(String tituloBuscado) {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM libros WHERE titulo LIKE ?";

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + tituloBuscado + "%"); // Busca títulos que contengan el texto
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Libro libro = new Libro(rs.getString("titulo"), rs.getString("autor"));
                if (rs.getInt("prestado") == 1) {
                    libro.prestar();
                }
                libros.add(libro);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar libros: " + e.getMessage());
        }
        return libros;
    }

    // Actualiza el estado a "prestado" (1)
    public String prestarLibro(String titulo) {
        String sql = "UPDATE libros SET prestado = 1 WHERE titulo = ? AND prestado = 0";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            int filasAfectadas = pstmt.executeUpdate();
            if (filasAfectadas > 0) {
                return "Libro prestado correctamente.";
            } else {
                return "El libro no existe o ya estaba prestado.";
            }
        } catch (SQLException e) {
            return "Error al prestar el libro: " + e.getMessage();
        }
    }

    // Actualiza el estado a "no prestado" (0)
    public String devolverLibro(String titulo) {
        String sql = "UPDATE libros SET prestado = 0 WHERE titulo = ? AND prestado = 1";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            int filasAfectadas = pstmt.executeUpdate();
            if (filasAfectadas > 0) {
                return "Libro devuelto correctamente.";
            } else {
                return "El libro no existe o no estaba prestado.";
            }
        } catch (SQLException e) {
            return "Error al devolver el libro: " + e.getMessage();
        }
    }
}