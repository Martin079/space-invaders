package main;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

public class AlienDisparador {
    private int x, y;//posicion
    private int ancho = 30;//tamaño
    private int alto = 20;
    private int velocidadX = 1;
    private int velocidadY = 20;
    private int vida = 1;
    private int puntos = 10;
    private Color color = Color.RED;
    private Random random = new Random();//para aleatorizar los disparos


//posicion actual
    public AlienDisparador(int x, int y) {
        this.x = x;
        this.y = y;
    }

//velocidad y movimiento
    public void mover(int anchoPantalla) {
        x += velocidadX;
        if (x <= 0 || x + ancho >= anchoPantalla) {
            velocidadX = -velocidadX;
            y += velocidadY;
        }
    }

//la probabilidad segun la funcion actualizar del panel
    public boolean deberiaDisparar() {
        // 1% de probabilidad de disparar por ciclo
        return random.nextInt(100) == 0;
    }

    public void dibujar(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, ancho, alto);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, ancho, alto);
    }

//colision y puntos
    public void recibirDisparo() { vida--; }
    public boolean estaMuerto() { return vida <= 0; }

    public int getPuntos() { return puntos; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
}
