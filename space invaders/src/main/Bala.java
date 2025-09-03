package main;

import java.awt.*;

public class Bala {
    private int x, y; //posicion
    private int ancho = 4;   // ancho de la bala
    private int alto = 10;   // alto de la bala
    private int velocidad = 5;

//posicion actual
    public Bala(int x, int y) {
        this.x = x;
        this.y = y;
    }
//velocidad
    public void mover() {
        y -= velocidad;
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.PINK);
        g.fillRect(x, y, ancho, alto);
    }

//tomar posicion actual para colision
    public int getY() { return y; }
    public int getX() { return x; }
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
}
