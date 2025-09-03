package main;

import java.awt.*;

public class Nave {
    private int x, y;
    private int ancho, alto;
    private int velocidad;

//tomar tamaño de la pantalla
    private int anchoPantalla, altoPantalla;

//acomodar el tamaño de la nave segun el tamaño de la pantalla
    public Nave(int x, int y, int anchoPantalla, int altoPantalla) {
        this.anchoPantalla = anchoPantalla;
        this.altoPantalla = altoPantalla;

        this.ancho = anchoPantalla / 15;
        this.alto = altoPantalla / 20;
        this.x = x - ancho/2; 
        this.y = y;
        this.velocidad = anchoPantalla / 200; // velocidad segun tamaño pantalla
    }

//movimientos
    public void moverIzquierda() {
        if (x > 0) x -= velocidad;
    }

    public void moverDerecha() {
        if (x + ancho < anchoPantalla) x += velocidad;
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.PINK);
        g.fillRect(x, y, ancho, alto);
    }

    // tomar posicion y tamaño para colision
    public int getX() { return x; }
    public int getY() { return y; }
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; } 
}
