import javax.swing.UIManager;
import java.io.IOException;

/**
 * El main, nada mas llama a interfaz
 */
public class Main {

    public static void main(String[] args) throws IOException {

        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
            // También puedes usar:
            // "javax.swing.plaf.nimbus.NimbusLookAndFeel"
        } catch (Exception e) {
            e.printStackTrace();
        }

        Interfaz interfaz = new Interfaz();
    }
}