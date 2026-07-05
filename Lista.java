/**
 * Clase creada por el profesor en lecciones se le cambió unicamente que en vez de recibir int, reciba Strings
 * @author Edgar Casasola
 */
public class Lista {

   Celda primera;
   Celda ultima;
   int largo;
   
   public Lista(){
      this.primera = null;
      this.ultima = null;
      this.largo = 0;
   }
   public boolean estaVacia(){
      return primera==null;
   }
   public void agregarAlFinal(int elemento){
      Celda nueva = new Celda(elemento);
      if(estaVacia()){
         this.primera = nueva;
         this.ultima = nueva;
      } 
      else {
        this.ultima.siguiente = nueva;
        this.ultima = nueva;
      }
   }
   
   public void agregarAlInicio(int frec){
      Celda nueva = new Celda(frec);
       if(estaVacia()){
           this.primera = nueva;
           this.ultima = nueva;
       } 
       else {
           nueva.siguiente = this.primera;
           primera = nueva;
       }
   }

   public void insertarPalabra(Celda nueva){

     if(estaVacia()){
         this.primera = nueva;
         this.ultima = nueva;
     }

     else{
         this.ultima.siguiente = nueva;
         this.ultima = nueva;
     }
     this.largo++;
  }
  
  public int obtenerPorPosicion(int indice){
   int contador = 0;
   Celda temporal = primera;
   while(contador < indice){
       temporal = temporal.obtenerElSiguiente();
       contador++;
       
    }
   return temporal.obtenerElemento();
}
   
   
public void insertar(int pos, int elemento){
   Celda nueva = new Celda(elemento);
   Celda actual = primera;
   int i = 0;
   if(pos == 0){
      agregarAlInicio(elemento);
   }
   else{
      while(i < pos-1 && actual!=null){
         actual = actual.siguiente;
         i++;
      }
      if(i == pos-1){
         nueva.siguiente = actual.siguiente;
         actual.siguiente = nueva;
         if(ultima == actual){
            ultima = ultima.siguiente;
         }
             
      } 
      else {
         System.err.println("Warning: posicion no válida "+pos);
      }           
           
   }
}
 
  
  public Celda devolverPosicion(int posicion){
     Celda actual = primera;
     for(int i = 1; i < posicion; ++i){
        actual = actual.siguiente;
     }
     return actual;
  }
   
   public String toString(){
     String tira="";
     if(primera!=null){
        tira+= primera;  
     }
     return tira;
   }
  
}










