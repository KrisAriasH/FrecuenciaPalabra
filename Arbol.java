import javax.swing.*;
import java.awt.*;

/**
 * Clase creada por el profesor en lecciones
 * @auhor Edgar Casasola
 */
public class Arbol {
    public static final int HIJOS = 2; // Binario 2 hijos
    public static final int IZQ = 0;
    public static final int DER = 1;
    
    private class Nodo {
       public int elemento;
       public Nodo hijo[];
       
       public Nodo(int elemento){
           this.elemento  = elemento;
           hijo = new Nodo [HIJOS]; // hijo[IZQ] y el hijo[DER] quedan en null
       }
    
       public void insertar(int elemento){
          int lado= DER;
          if(hijo[lado]==null){
             hijo[lado]=new Nodo( elemento );
          }
          else {
              lado = IZQ;
              if(hijo[lado]==null){
                  hijo[lado]=new Nodo( elemento );
              }else {
                  hijo[lado].insertar( elemento);
              }
          }
       }
    
       public String toString(){
          String elementos="";
           elementos+= " "+elemento;
           if(hijo[IZQ]!=null){
             elementos+= hijo[IZQ]; // LLAMA A hijo[IZQ].toString();   
          }
          if(hijo[DER]!=null){
             elementos+= hijo[DER];  // LLAMA A hijo[DER].toString(); 
          }
          return elementos;
       }
    }
	//Referencias:
	//Chaiken, S. (2012). Displayble binary tree. [Source code]. Recuperado de: http://www.cs.albany.edu/~sdc/CSI201/Fal10/Classes/C37/Source%20Code/Chapter%2022/DisplayableBinaryTree.java
	private class mostrarArbol extends JPanel{
        
        public mostrarArbol(Nodo nodo)
        {           
           setBorder(BorderFactory.createEtchedBorder());
           setLayout(new BorderLayout());
           if (nodo != null) 
           {          
               String elemento = String.valueOf(nodo.elemento);  
               int pos = SwingConstants.CENTER;
               JLabel rootLabel = new JLabel(elemento, pos);                         
               this.add(rootLabel, BorderLayout.NORTH);
               JPanel panel = new JPanel(new GridLayout(1, 2));
               panel.add(new mostrarArbol(nodo.hijo[IZQ]));
               panel.add(new mostrarArbol(nodo.hijo[DER]));
               this.add(panel);
           }       
        }   
    }
    
    
    private Nodo raiz;
    private int [] vector;
    public int altura = 0;
    
    public Arbol(int[] vector){

        raiz=null;
        this.vector = vector;
    }

    public void insertar(){
        for(int i = vector.length-1; i > -1; --i) {
            if (raiz == null) {
                raiz = new Nodo(vector[i]);
                ++altura;
            } else {
                raiz.insertar(vector[i]);
                ++altura;
            }
        }
    }

    public String toString(){
       String elementos = "";
       if(raiz!=null){
          elementos+=""+raiz; 
       }
       return elementos;
    }
	
	public JPanel mostrarArbolGrafico(){
		return new mostrarArbol(raiz);
	}
    
}
