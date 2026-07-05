import java.io.IOException;
import java.util.Arrays;

public class Demo{
	public static void main(String argv[]){
		App app = new App("palabras.txt");
		try {
			app.contarPalabras();
		} catch (IOException e) {
			e.printStackTrace();
		}

		app.redefinirVectores();
		app.ordenarFrecuencia();
		app.ordenarAlfabetico();
		int[] v = app.generarArray(app.generarListaCompleta(app.getLista()));
		Principal principal = new Principal(app.encontradas);


	}
}