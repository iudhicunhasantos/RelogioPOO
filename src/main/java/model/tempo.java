package model;
import java.util.Scanner;
public class tempo {

    private int seg;
    private int min;
    private int hora;

    public tempo() {
        this(0, 0, 0);
    }

    public tempo(int hora, int min, int seg) {
        this.hora = hora;
        this.min = min;
        this.seg = seg;
           
    }

    public int getSeg() {
        return seg;
    }

    public int getMin() {
        return min;
    }

    public int gethora() {
        return hora;
    }

    public void setSeg(int seg) {
        this.seg = seg;
    }

    public void setMin(int min) {
        this.min = min;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }
    
    public int Tempototal(){
    return seg = ((((hora * 60) + min) * 60) + seg);
    }
    public void imprimir(){
    System.out.println("segundos: " + seg);
    }
}
