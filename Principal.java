import javax.swing.JFrame;
import java.awt.Container;
import java.awt.BorderLayout;
import javax.swing.ImageIcon;
 /**
 * clase Principal
 * Crea la ventana para el cuadro
 * @version 02
 */
public class Principal extends JFrame {
	private String[] palabras;
    public Principal(String[] palabras){
		Imagenes imagen = new Imagenes();
		this.palabras = palabras;
       setTitle("CUADRO DE FRECUENCIA"); // invoca a JFrame( String titulo)
       setSize(500,500);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	   this.setIconImage(imagen.imagen1.getImage());
       Cuadro cuadro = new Cuadro(palabras);
       Container contenedor = getContentPane();
       contenedor.add(BorderLayout.CENTER,cuadro);
       setVisible(true);
    }

}
