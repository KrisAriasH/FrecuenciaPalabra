import javax.swing.*;
import java.awt.*;
import java.util.Scanner;
/**
 * clase Cuadro
 *
 * @version 03
 */
public class Cuadro extends JPanel {
    private int x;
    private int y;
    private int i; 
    private int cantidadLineas;
    private String texto;
    private String[] elementos;
    public Cuadro(String[] elementos0){
        x = 500;
        y = 500;
        i = 0; //para moverse en el array
        elementos = elementos0;
        cantidadLineas=elementos.length-1; //(se ocupa una linea menos)
        if (elementos.length==0){
            texto = "vacio";
        } 
        else {
            texto = elementos[0];
        }  
    }

    /**
     *   Dibujando 101
     **/
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.drawRect(0,0,x,y);      
        if(cantidadLineas<=1){
            if(cantidadLineas<0 ){
                g.drawString(texto,x/2,y/2);
            }
            if(cantidadLineas==0 ){
                g.drawString(texto,x/2,y/2); 
            }
            if(cantidadLineas==1){
                g.drawLine(y/2,0,x/2,y);            //linea vertical
                texto = elementos[i++];
                g.drawString(texto,x/4,y/2);         //texto izquierda
                texto = elementos[i++];
                g.drawString(texto,(x/2)+(x/4),y/2); //texto derecha
            }
        }
        else{  
            if(cantidadLineas % 2 == 0){//si es par
                while(cantidadLineas>0){
                    texto = elementos[i++];
                    g.drawString(texto,(x/2)+(x/4),y/2); //texto derecha
                    texto = elementos[i++];
                    g.drawString(texto,x/4,(y/2)+(y/4)); //texto izquierda
                    g.drawLine(y/2,0,x/2,y);  //linea vertical
                    g.drawLine(0,y/2,y/2,y/2);//linea horizontal
                    x=x/2;
                    y=y/2;
                    cantidadLineas=cantidadLineas-2;
                }
                texto = elementos[i++];
                g.drawString(texto,x/4,(y/2)+(y/4));
            }
            else{
                texto = elementos[i++];
                g.drawString(texto,(x/2)+(x/4),y/2); //texto derecha

                texto = elementos[i++];
                g.drawString(texto,x/4,(y/2)+(y/4)); //texto izquierda

                g.drawLine(y/2,0,x/2,y);//linea vertical
                --cantidadLineas;
                while(cantidadLineas>0){
                    g.drawLine(0,y/2,y/2,y/2);  //linea horizontal
                    x=x/2;
                    y=y/2;
                    texto = elementos[i++];
                    g.drawString(texto,(x/2)+(x/4),y/2); //texto derecha
                    texto = elementos[i++];
                    g.drawString(texto,x/4,(y/2)+(y/4)); //texto izquierda
                    g.drawLine(y/2,0,x/2,y);    //linea vertical
                    cantidadLineas=cantidadLineas-2;
                }
            }
        }
    }
}
