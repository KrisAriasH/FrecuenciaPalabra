import javax.swing.JOptionPane;

/**
 * Crea la ventana que muestra la lista de las palabras con su orden de frecuencia
 * @version 0.0
 */
public class VentanaLista {
    String texto;

    public VentanaLista(String texto){

        this.texto = texto;

        JOptionPane.showMessageDialog(null, "" + texto, "Lista", JOptionPane.INFORMATION_MESSAGE);
    }

}
