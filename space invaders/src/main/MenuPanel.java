package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MenuPanel extends JPanel {
    public MenuPanel(JPanel contenedor, CardLayout layout, int ancho, int alto) {
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        JLabel titulo = new JLabel("SPACE INVADERS", SwingConstants.CENTER);//nombre juego
        titulo.setFont(new Font("Arial", Font.BOLD, 60));
        titulo.setForeground(Color.WHITE);

    //Boton jugar
        JButton btnJugar = new JButton("Jugar");
        btnJugar.setFont(new Font("Arial", Font.BOLD, 30));
        btnJugar.setForeground(Color.BLACK);
        btnJugar.setBackground(Color.WHITE);
        btnJugar.setFocusPainted(false);
        btnJugar.setBorderPainted(false);
        btnJugar.setContentAreaFilled(true);

//pasar al contador
        btnJugar.addActionListener((ActionEvent e) -> {
            layout.show(contenedor, "Contador"); 
        });

    //acomodar en el centro
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.insets = new Insets(20,20,20,20);
        add(titulo, gbc);

        gbc.gridy = 1;
        add(btnJugar, gbc);
    }
}
