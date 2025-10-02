// Archivo: BibliotecaGUI.java
package biblioteca;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class bibliotecaGUI extends JFrame {

    // La GUI ahora se comunica con la clase de gestión
    private final gestionBiblioteca gestion;

    public bibliotecaGUI() {
        this.gestion = new gestionBiblioteca(); // Instancia la lógica de negocio

        setTitle("Sistema de Gestión de Biblioteca");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- Componentes de la UI ---
        JButton btnAgregar = new JButton("Agregar libro");
        JButton btnListar = new JButton("Listar libros");
        JButton btnBuscar = new JButton("Buscar libro");
        JButton btnPrestar = new JButton("Prestar libro");
        JButton btnDevolver = new JButton("Devolver libro");
        JButton btnSalir = new JButton("Salir");

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 5, 5));
        panel.add(btnAgregar);
        panel.add(btnListar);
        panel.add(btnBuscar);
        panel.add(btnPrestar);
        panel.add(btnDevolver);
        panel.add(btnSalir);

        add(panel);

        // --- Acciones de botones (delegando a la clase de gestión) ---
        btnAgregar.addActionListener(e -> agregarLibro());
        btnListar.addActionListener(e -> listarLibros());
        btnBuscar.addActionListener(e -> buscarLibro());
        btnPrestar.addActionListener(e -> prestarLibro());
        btnDevolver.addActionListener(e -> devolverLibro());
        btnSalir.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Saliendo...");
            System.exit(0);
        });
    }

    private void agregarLibro() {
        String titulo = JOptionPane.showInputDialog(this, "Ingrese título del libro:");
        if (titulo == null || titulo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Título inválido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String autor = JOptionPane.showInputDialog(this, "Ingrese autor del libro:");
        if (autor == null || autor.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Autor inválido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        gestion.agregarLibro(titulo.trim(), autor.trim());
        JOptionPane.showMessageDialog(this, "Libro agregado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    private void listarLibros() {
        List<Libro> libros = gestion.getLibros();
        if (libros.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay libros en la biblioteca.");
            return;
        }

        StringBuilder sb = new StringBuilder("Libros en la biblioteca:\n\n");
        for (Libro libro : libros) {
            sb.append(libro.toString()).append("\n");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(350, 200));
        JOptionPane.showMessageDialog(this, scrollPane, "Listado de libros", JOptionPane.INFORMATION_MESSAGE);
    }

    private void buscarLibro() {
        String tituloBuscado = JOptionPane.showInputDialog(this, "Ingrese título a buscar:");
        if (tituloBuscado == null || tituloBuscado.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Título inválido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Libro> resultados = gestion.buscarLibro(tituloBuscado);

        if (resultados.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se encontró ningún libro con ese título.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (Libro libro : resultados) {
                sb.append(libro.toString()).append("\n");
            }
            JOptionPane.showMessageDialog(this, sb.toString(), "Resultados de búsqueda", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void prestarLibro() {
        String titulo = JOptionPane.showInputDialog(this, "Ingrese título del libro a prestar:");
        if (titulo != null && !titulo.trim().isEmpty()) {
            String mensaje = gestion.prestarLibro(titulo);
            JOptionPane.showMessageDialog(this, mensaje);
        } else {
            JOptionPane.showMessageDialog(this, "Título inválido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void devolverLibro() {
        String titulo = JOptionPane.showInputDialog(this, "Ingrese título del libro a devolver:");
         if (titulo != null && !titulo.trim().isEmpty()) {
            String mensaje = gestion.devolverLibro(titulo);
            JOptionPane.showMessageDialog(this, mensaje);
        } else {
            JOptionPane.showMessageDialog(this, "Título inválido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // El método main para ejecutar la aplicación
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            bibliotecaGUI ventana = new bibliotecaGUI();
            ventana.setVisible(true);
        });
    }
}