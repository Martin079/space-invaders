package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class Panel extends JPanel implements ActionListener, KeyListener {

    private Nave nave;
    private ArrayList<Bala> balas;
    private ArrayList<BalaAlien> balasAlien; 
    private Timer timer;
    private boolean[] teclas;
    private int[][] estrellas;
    private boolean pausado = false;
    private long ultimoDisparo = 0;
    private final int tiempoEntreBalas = 300; // milisegundos

    private int anchoPantalla, altoPantalla;

    // Botón de pausa
    private JButton btnContinuar;

    // Barra superior
    private int vidas = 3;
    private int puntos = 0;
    private int nivel = 1;
    private boolean gameOver = false; // para saber si perdio

    // Nivel y enemigos
    private Nivel nivelActual;
    private ArrayList<AlienBasico> enemigos;
    private ArrayList<Kamikaze> kamikazes;
    private ArrayList<AlienDisparador> disparadores; 

    private boolean mostrarMensajeNivel = false;
    private int timerMensaje = 0;

    public Panel(int ancho, int alto) {
        this.anchoPantalla = ancho;
        this.altoPantalla = alto;

        setPreferredSize(new Dimension(anchoPantalla, altoPantalla));
        setBackground(Color.BLACK);
        setFocusable(true);
        setLayout(null);
        addKeyListener(this);

        nave = new Nave(anchoPantalla / 2, altoPantalla - altoPantalla / 8, anchoPantalla, altoPantalla);
        balas = new ArrayList<>();
        balasAlien = new ArrayList<>();
        teclas = new boolean[256];

        generarEstrellas(250);

        // Botón Continuar
        btnContinuar = new JButton("Continuar");
        btnContinuar.setFont(new Font("Arial", Font.BOLD, 30));
        btnContinuar.setForeground(Color.BLACK);
        btnContinuar.setBackground(Color.WHITE);
        btnContinuar.setFocusPainted(false);
        btnContinuar.setBorderPainted(false);
        btnContinuar.setContentAreaFilled(true);
        btnContinuar.setBounds(anchoPantalla / 2 - 150, altoPantalla / 2 - 30, 300, 60);
        btnContinuar.setVisible(false);
        btnContinuar.addActionListener(e -> {
            pausado = false;
            btnContinuar.setVisible(false);
            requestFocusInWindow();
        });
        add(btnContinuar);

        // Cargar primer nivel
        nivelActual = new Nivel(nivel, anchoPantalla);
        enemigos = nivelActual.getEnemigos();
        kamikazes = nivelActual.getKamikazes();
        disparadores = nivelActual.getDisparadores();

        timer = new Timer(16, this); // 60 fps
        timer.start();
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) requestFocusInWindow();
    }

    private void generarEstrellas(int cantidad) {
        estrellas = new int[cantidad][2];
        Random rand = new Random();
        for (int i = 0; i < cantidad; i++) {
            estrellas[i][0] = rand.nextInt(anchoPantalla);
            estrellas[i][1] = rand.nextInt(altoPantalla);
        }
    }

//verificar si el juego esta pausado o no
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!pausado) actualizar();
        repaint();
    }

    private void actualizar() {
        if (gameOver) return;

        // Movimiento de la nave
        if (teclas[KeyEvent.VK_A]) nave.moverIzquierda();
        if (teclas[KeyEvent.VK_D]) nave.moverDerecha();

        // Movimiento de balas del jugador
        ArrayList<Bala> eliminarBalas = new ArrayList<>();
        for (Bala b : balas) {
            b.mover();
            if (b.getY() < 0) eliminarBalas.add(b);
        }

        // Movimiento de aliens basicos
        enemigos.forEach(a -> a.mover(anchoPantalla));

        // Movimiento y ataque de kamikazes
        for (Kamikaze k : kamikazes) {
            if (!k.isAtacando()) {
                if (Math.random() < 0.005) {
                    k.iniciarAtaque(nave.getX() + nave.getAncho() / 2, nave.getY() + nave.getAlto() / 2);
                }
            }
            k.actualizar();
        }

        // Movimiento de disparadores + posibilidad de disparo
        for (AlienDisparador d : disparadores) {
            d.mover(anchoPantalla);
            if (d.deberiaDisparar()) {
                balasAlien.add(new BalaAlien(d.getX() + d.getAncho() / 2, d.getY() + d.getAlto()));
            }
        }

        // Movimiento de balasAlien
        ArrayList<BalaAlien> eliminarBalasAlien = new ArrayList<>();
        for (BalaAlien ba : balasAlien) {
            ba.mover();
            if (ba.getY() > altoPantalla) eliminarBalasAlien.add(ba);
        }
        balasAlien.removeAll(eliminarBalasAlien);

        // Colisiones balas jugador - aliens basicos
        ArrayList<AlienBasico> eliminarAliens = new ArrayList<>();
        for (Bala b : balas) {
            for (AlienBasico a : enemigos) {
                if (b.getX() < a.getX() + a.getAncho() &&
                    b.getX() + b.getAncho() > a.getX() &&
                    b.getY() < a.getY() + a.getAlto() &&
                    b.getY() + b.getAlto() > a.getY()) {

                    a.recibirDisparo();
                    eliminarBalas.add(b);

                    if (a.estaMuerto()) {
                        eliminarAliens.add(a);
                        setPuntos(puntos + a.getPuntos());
                    }
                }
            }
        }
        enemigos.removeAll(eliminarAliens);

        // Colisiones balas jugador - kamikazes
        ArrayList<Kamikaze> eliminarKamikazes = new ArrayList<>();
        for (Bala b : balas) {
            for (Kamikaze k : kamikazes) {
                if (b.getX() < k.getX() + k.getAncho() &&
                    b.getX() + b.getAncho() > k.getX() &&
                    b.getY() < k.getY() + k.getAlto() &&
                    b.getY() + b.getAlto() > k.getY()) {

                    k.recibirDisparo();
                    eliminarBalas.add(b);

                    if (k.estaMuerto()) {
                        eliminarKamikazes.add(k);
                        setPuntos(puntos + k.getPuntos());
                    }
                }
            }
        }
        kamikazes.removeAll(eliminarKamikazes);

        // Colisiones balas jugador - disparadores
        ArrayList<AlienDisparador> eliminarDisparadores = new ArrayList<>();
        for (Bala b : balas) {
            for (AlienDisparador d : disparadores) {
                if (b.getX() < d.getX() + d.getAncho() &&
                    b.getX() + b.getAncho() > d.getX() &&
                    b.getY() < d.getY() + d.getAlto() &&
                    b.getY() + b.getAlto() > d.getY()) {

                    d.recibirDisparo();
                    eliminarBalas.add(b);

                    if (d.estaMuerto()) {
                        eliminarDisparadores.add(d);
                        setPuntos(puntos + d.getPuntos());
                    }
                }
            }
        }
        disparadores.removeAll(eliminarDisparadores);
        balas.removeAll(eliminarBalas);

        // Colisiones kamikaze - nave
        ArrayList<Kamikaze> kamikazesChocados = new ArrayList<>();
        for (Kamikaze k : kamikazes) {
            if (k.getX() < nave.getX() + nave.getAncho() &&
                k.getX() + k.getAncho() > nave.getX() &&
                k.getY() < nave.getY() + nave.getAlto() &&
                k.getY() + k.getAlto() > nave.getY()) {

                kamikazesChocados.add(k);
                vidas--;

                if (vidas <= 0) gameOver = true;
            }
        }
        kamikazes.removeAll(kamikazesChocados);

        // Colisiones balasAlien - nave
        ArrayList<BalaAlien> balasQuePegaron = new ArrayList<>();
        for (BalaAlien ba : balasAlien) {
            if (ba.getX() < nave.getX() + nave.getAncho() &&
                ba.getX() + ba.getAncho() > nave.getX() &&
                ba.getY() < nave.getY() + nave.getAlto() &&
                ba.getY() + ba.getAlto() > nave.getY()) {

                balasQuePegaron.add(ba);
                vidas--;
                if (vidas <= 0) gameOver = true;
            }
        }
        balasAlien.removeAll(balasQuePegaron);

        // Cambio de nivel
        if (enemigos.isEmpty() && kamikazes.isEmpty() && disparadores.isEmpty()) {
            if (nivel < 3) {
                nivel++;
                nivelActual = new Nivel(nivel, anchoPantalla);
                enemigos = nivelActual.getEnemigos();
                kamikazes = nivelActual.getKamikazes();
                disparadores = nivelActual.getDisparadores();
                balasAlien.clear();

                mostrarMensajeNivel = true;
                timerMensaje = 120; 
            } else {
                mostrarMensajeNivel = true;
                timerMensaje = 180;
            }
        }

        if (mostrarMensajeNivel) timerMensaje--;
        if (timerMensaje <= 0) mostrarMensajeNivel = false;

        repaint();
    }

    @Override

    //dibujar todo
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Estrellas
        g.setColor(Color.WHITE);
        for (int[] e : estrellas) {
            g.fillRect(e[0], e[1], 2, 2);
        }

        // Barra superior
        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, anchoPantalla, 40);

        g.setColor(Color.GREEN);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Vida: " + vidas, 20, 25);
        g.setColor(Color.WHITE);
        g.drawString("Puntos: " + puntos, 120, 25);
        g.setColor(Color.CYAN);
        g.drawString("Nivel: " + nivel, 250, 25);

        // Dibujar nave y balas
        nave.dibujar(g);
        for (Bala b : balas) b.dibujar(g);

        // Dibujar aliens, kamikazes, disparadores y balasAlien
        enemigos.forEach(a -> a.dibujar(g));
        kamikazes.forEach(k -> k.dibujar(g));
        disparadores.forEach(d -> d.dibujar(g));
        for (BalaAlien ba : balasAlien) ba.dibujar(g);

        //pausa
        if (pausado) {
            g.setColor(new Color(0, 0, 0, 180));
            g.fillRect(0, 0, anchoPantalla, altoPantalla);
        }

        // Mensaje de nivel
        if (mostrarMensajeNivel) {
            g.setFont(new Font("Arial", Font.BOLD, 60));
            g.setColor(Color.WHITE);

            String msg;
            if (nivel >=3 ) {
                msg = "Juego Completado";
            } else {
                msg = "Nivel " + nivel;
            }

            int anchoTexto = g.getFontMetrics().stringWidth(msg);
            g.drawString(msg, (anchoPantalla - anchoTexto) / 2, altoPantalla / 2);
        }

    //mensaje perdiste
        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, altoPantalla / 6));
            String texto = "PERDISTE";
            int anchoTexto = g.getFontMetrics().stringWidth(texto);
            g.drawString(texto, (anchoPantalla - anchoTexto) / 2, altoPantalla / 2);
        }
    }

    // listeners
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            pausado = !pausado;
            btnContinuar.setVisible(pausado);
            if (pausado) btnContinuar.requestFocusInWindow();
            else requestFocusInWindow();
            return;
        }

        if (!pausado) {
            teclas[e.getKeyCode()] = true;

            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                long ahora = System.currentTimeMillis();
                if (ahora - ultimoDisparo >= tiempoEntreBalas) {
                    balas.add(new Bala(nave.getX() + nave.getAncho() / 2 - 2, nave.getY() - 10));
                    ultimoDisparo = ahora;
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) { teclas[e.getKeyCode()] = false; }
    @Override
    public void keyTyped(KeyEvent e) {}

    // Barra superior
    public void setVidas(int v) { this.vidas = v; repaint(); }
    public void setPuntos(int p) { this.puntos = p; repaint(); }
    public void setNivel(int n) { this.nivel = n; repaint(); }
}
