package main;

import java.awt.Graphics;
import java.awt.Color;

public class AlienBasico {
    private int x, y;//posicion
    private int ancho = 30;//tamaño
    private int alto = 20;
    private int velocidadX = 1; // velocidad horizontal
    private int velocidadY = 20; // al cambiar de dirección
    private int vida = 1;
    private int puntos = 2;
    private Color color = Color.YELLOW;

//posicion actual
    public AlienBasico(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Mueve horizontal y baja cuando choca con los bordes
    public void mover(int anchoPantalla) {
        x += velocidadX;
        if (x <= 0 || x + ancho >= anchoPantalla) {
            velocidadX = -velocidadX;
            y += velocidadY;
        }
    }

    public void dibujar(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, ancho, alto);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, ancho, alto);
    }


//disparo y colision con balas
    public void recibirDisparo() { vida--; }
    public boolean estaMuerto() { return vida <= 0; }
    public int getPuntos() { return puntos; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }

    // Setters para ancho y alto
    public void setAncho(int ancho) { this.ancho = ancho; }
    public void setAlto(int alto) { this.alto = alto; }
    
    //set posicion kamikaze
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }

}
