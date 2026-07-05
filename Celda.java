public class Celda {

    public String elemento;
    public Celda siguiente;
    public Celda anterior;
    public int frec;
    public int pos;

    public Celda(String elemento, int frec){
        this.elemento = elemento;
        this.frec = frec;
        siguiente = null;
        anterior = null;
    }
    public Celda(int frec){
        this.frec = frec;
        siguiente = null;
        anterior = null;
    }
    public Celda(String elemento){
    this.elemento = elemento;
    siguiente = null;
    anterior = null;
    }
    
    public String toString(){
        String tira = "";
        tira += elemento;
        if(siguiente != null){
            tira += " "+siguiente;
        }
        return tira;
    }
    public int obtenerElemento(){
        return frec;
    }
    public Celda obtenerElSiguiente(){
    
        return siguiente;
    }

}
