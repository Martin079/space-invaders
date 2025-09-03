package main;

import java.awt.Color;
import java.awt.Graphics;

public class Kamikaze {
    private int x, y;
    private int ancho = 30;
    private int alto = 30;
    private int posInicialX, posInicialY; //posicion fija a la que vuelve si no ataca
    private int targetX, targetY; //objetivo
    private boolean atacando = false;
    private int velocidad = 3; //velocidad de ataque

    private int vida = 1;  
    private int puntos = 5; 
//toma posicion actual y la incial
    public Kamikaze(int x, int y) {
        this.x = x;
        this.y = y;
        posInicialX = x;
        posInicialY = y;
    }

    // Ataque hacia jugador
    public void iniciarAtaque(int jugadorX, int jugadorY) {
        targetX = jugadorX;
        targetY = jugadorY;
        atacando = true;
    }

//actualiza el estado atacando
    public void actualizar() {
        if (atacando) {
            moverHacia(targetX, targetY);
            if (x == targetX && y == targetY) {
                atacando = false;
            }
        } else {
            moverHacia(posInicialX, posInicialY);
        }
    }

//movimiento de ataque y volver a posicion inicial
    private void moverHacia(int xDestino, int yDestino) {
        if (x < xDestino) x += velocidad;
        if (x > xDestino) x -= velocidad;
        if (Math.abs(x - xDestino) < velocidad) x = xDestino;

        if (y < yDestino) y += velocidad;
        if (y > yDestino) y -= velocidad;
        if (Math.abs(y - yDestino) < velocidad) y = yDestino;
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(x, y, ancho, alto);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, ancho, alto);
    }

   //restar vida
    public void recibirDisparo() {
        vida--;
    }

//condicion esta muerto
    public boolean estaMuerto() {
        return vida <= 0;
    }

    public int getPuntos() {
        return puntos;
    }

    // poicion actual para colision con bala y jugador
    public int getX() { return x; }
    public int getY() { return y; }
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
    public boolean isAtacando() { return atacando; }

    public void setAncho(int ancho) { this.ancho = ancho; }
    public void setAlto(int alto) { this.alto = alto; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
}
