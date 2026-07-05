import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

/**
 * Clase que presenta el menú principal para escoger un archivo.
 * @version 5.0
 */
public class Interfaz extends JFrame implements ActionListener {

    private JButton botonArchivo;
    private JFileChooser escogerArchivo;

    public String archivoNombre;
    public String texto;
    private int[] vector;
    private String[] palabras;

    /**
     * Constructor
     */
    public Interfaz() {

        Imagenes imagenes = new Imagenes();

        escogerArchivo = new JFileChooser();

        // Configuración de la ventana
        setTitle("Analizador de Frecuencia de Palabras");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setIconImage(imagenes.imagen1.getImage());

        Color fondo = new Color(245, 245, 245);
        getContentPane().setBackground(fondo);
        setLayout(new BorderLayout());

        // ---------- Título ----------
        JLabel titulo = new JLabel("Bienvenido", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titulo.setBorder(BorderFactory.createEmptyBorder(30, 10, 20, 10));

        // ---------- Descripción ----------
        JLabel descripcion = new JLabel(
                "<html><div style='text-align:center;'>"
                + "Seleccione un archivo de texto (.txt) para analizar<br>"
                + "la frecuencia de las palabras."
                + "</div></html>",
                SwingConstants.CENTER);

        descripcion.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JPanel centro = new JPanel();
        centro.setBackground(fondo);
        centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));

        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        descripcion.setAlignmentX(Component.CENTER_ALIGNMENT);

        centro.add(titulo);
        centro.add(Box.createVerticalStrut(10));
        centro.add(descripcion);

        // ---------- Botón ----------
        botonArchivo = new JButton("Seleccionar Archivo");
        botonArchivo.setFont(new Font("Segoe UI", Font.BOLD, 15));
        botonArchivo.setBackground(new Color(52, 152, 219));
        botonArchivo.setForeground(Color.WHITE);
        botonArchivo.setFocusPainted(false);
        botonArchivo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonArchivo.setPreferredSize(new Dimension(220, 45));
        botonArchivo.addActionListener(this);

        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(fondo);
        panelBoton.setBorder(BorderFactory.createEmptyBorder(20, 20, 40, 20));
        panelBoton.add(botonArchivo);

        add(centro, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);

        setVisible(true);
    }

    /**
     * Acción al presionar el botón.
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == botonArchivo) {

            int entrada = escogerArchivo.showOpenDialog(this);

            if (entrada == JFileChooser.APPROVE_OPTION) {

                archivoNombre = escogerArchivo.getSelectedFile().getName();

                try {
                    correr();
                    dispose();
                    new VentanaOpciones(texto, vector, palabras);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Error al leer el archivo.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    /**
     * Crea la aplicación y prepara los datos para las demás ventanas.
     */
    public void correr() throws IOException {

        App app = new App(archivoNombre);

        app.contarPalabras();
        app.redefinirVectores();
        app.ordenarFrecuencia();
        app.ordenarAlfabetico();

        texto = app.toString();
        vector = app.generarArray(app.generarListaCompleta(app.getLista()));
        palabras = app.encontradas;
    }
}