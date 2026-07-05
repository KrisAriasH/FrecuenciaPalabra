import java.util.Scanner;
import java.io.*;

/**
 * Clase App, ordena las palabras
 *
 */
public class App{
	
	private Lista listaDePalabras = new Lista();
	public String[] encontradas;
	public int[] contador;
	private String archivo;

	/**
	 * Constructor
	 * @param archivo
	 */
	public App(String archivo){
		this.archivo = archivo;
	}

	/**
	 * Genera una lista a partir de un archivo
	 * @param texto
	 * @return Lista
	 */

	public Lista generarTexto(String texto){
		Lista palabras = new Lista();
		String palabra = "";

		for(int i = 0; i < texto.length(); i++){
			if(texto.charAt(i) == ' '){
				Celda celda = new Celda(texto);
				palabras.insertarPalabra(celda);
				palabra = "";
			}
			palabra += texto.charAt(i);
		}
		return palabras;

	}

	/**
	 * Cacula el largo de la lista de generarTexto
	 * @return largo de la lista(int)
	 * @throws IOException
	 */
	public int largoLista() throws IOException{
		
		File archivoDeTexto = new File(archivo);
		FileReader fileReader = new FileReader(archivoDeTexto);
		Scanner entrada = new Scanner(archivoDeTexto);
		BufferedReader bufferedReader = new BufferedReader(fileReader);
		String linea;
		String texto = "";
		String palabra = " ";

		while((linea = bufferedReader.readLine()) != null){
			texto += linea;
			texto += " ";
		}
		bufferedReader.close();
		

		Lista palabras = generarTexto(texto);
		int numeroDePalabras = palabras.largo;
		contador = new int [numeroDePalabras];
		encontradas = new String [numeroDePalabras];

		for(int i = 0; i < numeroDePalabras; ++i){
			palabra = entrada.next();
			Celda celda = new Celda(palabra);
			this.listaDePalabras.insertarPalabra(celda);
		}
		entrada.close();

		return numeroDePalabras;

	}

	/**
	 * encuentra las palabras que hay u las cuenta
	 * @throws IOException
	 */
	public void contarPalabras() throws IOException {
		String palabraActual = " ";
		boolean encontrada = false;
		int largoDeLaLista = largoLista();		
		for(int i = 0; i < largoDeLaLista ; ++i) {
			palabraActual = listaDePalabras.devolverPosicion(i).elemento;
			if(encontradas[0] == null){
				encontradas[0] = palabraActual;
				sumarPalabras(0);
			}
			else{
				int j = 0;
				encontrada = false;
				while(j < encontradas.length && encontrada == false){
					if(encontradas[j] != null){
						encontrada = verificarPalabra(j, palabraActual);
					}
					++j;
				}
				if(encontrada){
					sumarPalabras(j-1);
				}
				else{
					int k = 0;
					while(encontradas[k] != null){
						++k;
					}
					encontradas[k] = palabraActual;
					sumarPalabras(k);
				}
			}
		}
		
	}

	/**
	 * Suma las palaras en una posicion
	 * @param posicion
	 */
	public void  sumarPalabras(int posicion){
		++contador[posicion];
	}

	/**
	 * Verifica si una palabra ya fue encontrada
	 * @param posicion
	 * @param palabra
	 * @return Si la encontro o no
	 */
	public boolean verificarPalabra(int posicion, String palabra) {
		boolean encontrada = false;
		if(encontradas[posicion].equals(palabra)){
			encontrada = true;
		}
		
		return encontrada;

	}

	/**
	 * Metodo que redefine los vectores para que sean normales
	 */
	public void redefinirVectores(){
		int cantidad = 0;
		while(encontradas[cantidad] != null){
			++cantidad;
		}
		String[] nuevo = new String[cantidad];
		int[] nuevoNum = new int [cantidad];

		for(int i = 0; i < cantidad; ++i){
			nuevo[i] = encontradas[i];
			nuevoNum[i] = contador[i];
		}
		this.encontradas = nuevo;
		this.contador = nuevoNum;

	}

	/**
	 * Ordena los dos vectores por frecuencia
	 */
	public void ordenarFrecuencia(){
		int numeroCambio = 0;
		String palabraCambio = " ";

        for(int i = 0; i < encontradas.length; ++i){
            for (int j = 0; j < encontradas.length-i-1; ++j){
                if(contador[j] > contador[j+1]){
                    numeroCambio = contador[j];
					palabraCambio = encontradas[j];
                    contador[j] = contador[j+1];
					encontradas[j] = encontradas[j+1];
                    contador[j+1] = numeroCambio;
					encontradas[j+1] = palabraCambio;
                }
            }
        }
	}

	/**
	 * Ordena el vector de encontradas alfabéticamente
	 */
	public void ordenarAlfabetico(){
		String palabraCambio = " ";
		int numCambio = 0;

		for(int i = 0; i < encontradas.length; ++i){
			if(contador[i] == contador[i+1]){
				if(encontradas[i].compareTo(encontradas[i+1]) > 0){
					palabraCambio = encontradas[i];
					numCambio = contador[i];
					encontradas[i] = encontradas[i+1];
					encontradas[i+1] = palabraCambio;
					contador[i] = contador[i+1];
					contador[i+1] = numCambio;
					i = -1;
				}
			}
			++i;
		}
	}

	/**
	 * devuelve la lista creada por generarTexto
	 * @return Lista
	 */
	public Lista getLista(){

		Lista lista = new Lista();
		
		for(int i=0; i< contador.length;i++){
			Celda nodo = new Celda(encontradas[i],contador[i]);
			lista.insertarPalabra(nodo);

		}
		return lista;


	}

	/**
	 * Un to string de los vectores
	 * @return String
	 */
	public String toString(){
		String tira = "";
		for(int i = encontradas.length-1; i > -1; --i){
			tira += "" + contador[i] + " " + encontradas[i] + "\n";
		}
		return tira;
	}

	/**
	 * Crea la lista para hacer el arbol
	 * @param lista
	 * @return lista
	 */
	public Lista generarListaCompleta(Lista lista){

		int valor1;
		int valor2;
		int resultado = 0;
		
		for(int i = 0; i < lista.largo-1; i++){

			valor1 = lista.obtenerPorPosicion(i);
			valor2 = lista.obtenerPorPosicion(i+1);
			resultado = valor1 + valor2;
			lista.insertar(i+2, resultado);

			i++;
			lista.largo++;
		}

		return lista;
	}

	/**
	 * Genera el array para el arbol
	 * @param lista
	 * @return array
	 */
	public int[] generarArray(Lista lista){

		int[] array = new int[lista.largo];

		for(int i = 0; i < array.length; i++){
			array[i] = lista.obtenerPorPosicion(i);
		}
		
		return array;
	}

	
}