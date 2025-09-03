package main;

import javax.swing.*;
import java.awt.*;
/*panel contador cuando se le da a jugar*/ 
public class ContadorPanel extends JPanel {
    private JLabel etiqueta;
    private int contador = 5;
    private Timer timer;

    public ContadorPanel(JPanel contenedor, CardLayout layout, int ancho, int alto) {
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        etiqueta = new JLabel("5", SwingConstants.CENTER);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 80));
        etiqueta.setForeground(Color.WHITE);

        add(etiqueta);

        // Timer que baja de 5 a 1 
        timer = new Timer(1000, e -> {
            contador--;
            if (contador >= 1) {
                etiqueta.setText(String.valueOf(contador));
            } else {
                timer.stop();
                layout.show(contenedor, "Juego"); // cambia directo a Panel
            }
        });
    }

    // Reinicia el contador
    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) {
            contador = 5;
            etiqueta.setText(String.valueOf(contador));
            timer.start();
        } else {
            timer.stop();
        }
    }
}