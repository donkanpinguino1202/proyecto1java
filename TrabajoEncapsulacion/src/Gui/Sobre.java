package Gui;

import javax.swing.*;

public class Sobre extends JDialog {

    public Sobre (JFrame parent) {

        super(parent, true);

        setTitle("Sobre");
        setSize(300,200);
        setLocationRelativeTo(parent);

        JLabel lbl = new JLabel("Sistema de Control de Notas, Hecho con Java swing por: Julian David Arias A");
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        add(lbl);
    }
}