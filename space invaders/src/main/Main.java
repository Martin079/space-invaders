package main;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int ancho = screenSize.width;
        int alto = screenSize.height;

        JFrame ventana = new JFrame("Space Invaders");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setExtendedState(JFrame.MAXIMIZED_BOTH);
        ventana.setLocationRelativeTo(null);

        // CardLayout para  "pantallas"
        CardLayout cardLayout = new CardLayout();
        JPanel contenedor = new JPanel(cardLayout);

        // Crear pantallas
        MenuPanel menu = new MenuPanel(contenedor, cardLayout, ancho, alto);
        ContadorPanel contador = new ContadorPanel(contenedor, cardLayout, ancho, alto);
        Panel juego = new Panel(ancho, alto);

        // Agregar al contenedor
        contenedor.add(menu, "Menu");
        contenedor.add(contador, "Contador");
        contenedor.add(juego, "Juego");

        ventana.add(contenedor);
        ventana.setVisible(true);

        // Mostrar menu
        cardLayout.show(contenedor, "Menu");
    }
}
