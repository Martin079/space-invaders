package main;

import java.awt.Color;
import java.awt.Graphics;

public class BalaAlien {
    private int x, y;
    private int ancho = 4;
    private int alto = 10;
    private int velocidad = 4;

//posicion actual
    public BalaAlien(int x, int y) {
        this.x = x;
        this.y = y;
    }

//movimiento hacia abajo
    public void mover() {
        y += velocidad; 
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x, y, ancho, alto);
    }

//posicion para colision 
    public int getX() { return x; }
    public int getY() { return y; }
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
}
