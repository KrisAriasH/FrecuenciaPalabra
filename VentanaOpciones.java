import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * es la lase que muestra las 3 diferentes opciones del prgrama
 * @version 6.0
 */
public class VentanaOpciones implements ActionListener {

    private JFrame opciones;
    private JButton opcionLista;
    private JButton opcionArbol;
    private JButton opcionMapa;
    private JButton regresar;
    private String texto;
	private int[] vector;
	private String[] palabras;

    /**
     * Constructor
     * @param texto
     * @param v
     * @param palabras
     */
    public VentanaOpciones(String texto,int[] v, String[] palabras){
        this.texto = texto;
		this.vector = v;
		this.palabras = palabras;
        opciones = new JFrame();
        opcionLista = new JButton();
        opcionArbol = new JButton();
        opcionMapa = new JButton();
        regresar = new JButton();
        JPanel botonLista = new JPanel();
        JPanel botonArbol = new JPanel();
        JPanel botonMapa = new JPanel();
        JPanel botonRegresar = new JPanel();
        JPanel titulo = new JPanel();
        JLabel letrasTitulo = new JLabel();
        Imagenes imagenes = new Imagenes();

        letrasTitulo.setText("Seleccione una opcion:");
        letrasTitulo.setHorizontalAlignment(JLabel.CENTER);
        letrasTitulo.setVerticalAlignment(JLabel.CENTER);
        letrasTitulo.setFont(new Font("Arial", Font.PLAIN, 30));

        titulo.setBackground(new Color(0xD4DDE4));
        titulo.setBounds(40,0,400,50);
        titulo.setLayout(new BorderLayout());
        titulo.add(letrasTitulo);

        opcionLista.setHorizontalAlignment(JButton.CENTER);
        opcionLista.setVerticalAlignment(JButton.CENTER);
        opcionLista.setText("Mostrar Lista");
        opcionLista.setFont(new Font("Arial", Font.PLAIN, 13));
        opcionLista.setFocusable(false);
        opcionLista.setBackground(Color.lightGray);
        opcionLista.addActionListener(this);

        opcionArbol.setHorizontalAlignment(JButton.CENTER);
        opcionArbol.setVerticalAlignment(JButton.CENTER);
        opcionArbol.setText("Mostrar Arbol");
        opcionArbol.setFont(new Font("Arial", Font.PLAIN, 13));
        opcionArbol.setFocusable(false);
        opcionArbol.setBackground(Color.lightGray);
        opcionArbol.addActionListener(this);

        opcionMapa.setHorizontalAlignment(JButton.CENTER);
        opcionMapa.setVerticalAlignment(JButton.CENTER);
        opcionMapa.setText("Mostrar Mapa");
        opcionMapa.setFont(new Font("Arial", Font.PLAIN, 13));
        opcionMapa.setFocusable(false);
        opcionMapa.setBackground(Color.lightGray);
        opcionMapa.addActionListener(this);

        regresar.setHorizontalAlignment(JButton.CENTER);
        regresar.setVerticalAlignment(JButton.CENTER);
        regresar.setText("Regresar");
        regresar.setFont(new Font("Arial", Font.PLAIN, 13));
        regresar.setFocusable(false);
        regresar.setBackground(Color.lightGray);
        regresar.addActionListener(this);

        botonLista.setBackground(Color.lightGray);
        botonLista.setLayout(new BorderLayout());
        botonLista.setBounds(150,200,175,40);//175,40
        botonLista.add(opcionLista);

        botonArbol.setBackground(Color.lightGray);
        botonArbol.setLayout(new BorderLayout());
        botonArbol.setBounds(150,250,175,40);//175,40
        botonArbol.add(opcionArbol);

        botonMapa.setBackground(Color.lightGray);
        botonMapa.setLayout(new BorderLayout());
        botonMapa.setBounds(150,300,175,40);//175,40
        botonMapa.add(opcionMapa);

        botonRegresar.setBackground(Color.lightGray);
        botonRegresar.setLayout(new BorderLayout());
        botonRegresar.setBounds(150,350,175,40);//175,40
        botonRegresar.add(regresar);

        opciones.setSize(500, 500);
        opciones.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// dafault: hide on close, NOTHING_ON_CLOSE hace que el usuario no lo pueda cerrar
        opciones.setTitle("Opciones");
        opciones.setIconImage(imagenes.imagen1.getImage());
        opciones.getContentPane().setBackground(new Color(0xD4DDE4));
        opciones.setLayout(null);
        opciones.add(botonLista);
        opciones.add(botonArbol);
        opciones.add(botonMapa);
        opciones.add(botonRegresar);
        opciones.add(titulo);

        opciones.setVisible(true);

    }

    /**
     * Clase que lee cual boton fue presionado y que hacer
     * @param e
     */
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == opcionLista) {
            VentanaLista ventanaLista = new VentanaLista(texto);
        }
        else if(e.getSource() == opcionArbol){
            ArbolGrafico a = new ArbolGrafico(vector);
        }
        else if(e.getSource() == opcionMapa){
            Principal principal = new Principal(palabras);
        }
        else if(e.getSource() == regresar){
            opciones.dispose();
            Interfaz interfaz = new Interfaz();
        }
    }

    public void setTexto(String texto){
        this.texto = texto;
    }

}
