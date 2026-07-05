import javax.swing.*;
import java.awt.*;

/**
 * Clase que crea un arbol visible
 * @version 3.0
 */
public class ArbolGrafico extends JFrame {

    //Cuadro cuadro;
	Arbol arbol;

    public ArbolGrafico(int [] v){
        //cuadro = new Cuadro(arbol, i);
		this.arbol = new Arbol(v);
		this.arbol.insertar();
		Imagenes imagen = new Imagenes();
        this.setPreferredSize(new Dimension(500, 500));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// dafault: hide on close, NOTHING_ON_CLOSE hace que el usuario no lo pueda cerrar
        this.setTitle("Arbol Binario");
		this.setIconImage(imagen.imagen1.getImage());
        this.getContentPane().setBackground(new Color(0xD4DDE4));

        this.add(arbol.mostrarArbolGrafico());

        this.pack();
        this.setVisible(true);
    }

}
