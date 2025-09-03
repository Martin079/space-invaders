package main;

import java.util.ArrayList;

public class Nivel {
    private ArrayList<AlienBasico> enemigos;     // aliens básicos
    private ArrayList<Kamikaze> kamikazes;       // kamikazes
    private ArrayList<AlienDisparador> disparadores; // aliens que disparan
    private ArrayList<BalaAlien> balasAlien;     // balas de aliens


    public Nivel(int numeroNivel, int anchoPantalla) {
        enemigos = new ArrayList<>();
        kamikazes = new ArrayList<>();
        disparadores = new ArrayList<>();
        balasAlien = new ArrayList<>();
        cargarNivel(numeroNivel, anchoPantalla);
    }

//cargar el nivel
    private void cargarNivel(int numeroNivel, int anchoPantalla) {
        switch(numeroNivel) {
            case 1:
                cargarNivel1(anchoPantalla);
                break;

            case 2:
                cargarNivel1(anchoPantalla); // básicos
                cargarKamikazes(anchoPantalla, 5/*cantidad aliens*/); // kamikazes
                break;

            case 3:
                cargarNivel1(anchoPantalla);
                cargarKamikazes(anchoPantalla, 5);
                cargarDisparadores(anchoPantalla, 8); //aliens que disparan
                break;
        }
    }

//carga los aliens basicos y los acomoda segun el ancho de la pantalla
    private void cargarNivel1(int anchoPantalla) {
        int filas = 3;
        int columnas = 15;
        int anchoAlien = 30;
        int altoAlien = 30;
        int margen = 20;
        int espacioTotal = anchoPantalla - 2 * margen;
        int separacionX = (espacioTotal - columnas * anchoAlien) / (columnas - 1);
        int separacionY = 40;
        int inicioY = 50;

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                int x = margen + c * (anchoAlien + separacionX);
                int y = inicioY + f * (altoAlien + separacionY);
                AlienBasico alien = new AlienBasico(x, y);
                alien.setAncho(anchoAlien);
                alien.setAlto(altoAlien);
                enemigos.add(alien);
            }
        }
    }

//carga los camikazes segun el ancho de la pantalla
    private void cargarKamikazes(int anchoPantalla, int cantidad) {
        int margen = 20;
        int separacion = (anchoPantalla - 2 * margen) / (cantidad + 1);
        int y = 20;

        for (int i = 1; i <= cantidad; i++) {
            int x = margen + i * separacion;
            Kamikaze k = new Kamikaze(x, y);
            k.setAncho(30);
            k.setAlto(30);
            kamikazes.add(k);
        }
    }

//carga los aliens disparadores segun el ancho de la pantalla
    private void cargarDisparadores(int anchoPantalla, int cantidad) {
        int margen = 50;
        int separacion = (anchoPantalla - 2 * margen) / (cantidad - 1);
        int y = 100;

        for (int i = 0; i < cantidad; i++) {
            int x = margen + i * separacion;
            AlienDisparador d = new AlienDisparador(x, y);
            disparadores.add(d);
        }
    }

    //mover los aliens del nivel a panel
    public ArrayList<AlienBasico> getEnemigos() { return enemigos; }
    public ArrayList<Kamikaze> getKamikazes() { return kamikazes; }
    public ArrayList<AlienDisparador> getDisparadores() { return disparadores; }
    public ArrayList<BalaAlien> getBalasAlien() { return balasAlien; }
}
