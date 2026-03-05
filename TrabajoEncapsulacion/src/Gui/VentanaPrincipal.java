package Gui;

import javax.swing.*;
import Modelo.Datos;

public class VentanaPrincipal extends JFrame {

    private Datos modelo;

    public VentanaPrincipal() {

        modelo = new Datos();

        setTitle("Sistema Control de Notas");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnRegistrar = new JButton("Registrar Estudiante");
        btnRegistrar.setBounds(100,60,200,30);
        add(btnRegistrar);

        JButton btnConsultar = new JButton("Consultar Estudiantes");
        btnConsultar.setBounds(100,110,200,30);
        add(btnConsultar);

        JButton btnAcerca = new JButton("Sobre");
        btnAcerca.setBounds(100,160,200,30);
        add(btnAcerca);

        btnRegistrar.addActionListener(e -> {
            Promedio v = new Promedio(this, modelo);
            v.setVisible(true);
        });

        btnConsultar.addActionListener(e -> {
            Consultar v = new Consultar(this, modelo);
            v.setVisible(true);
        });

        btnAcerca.addActionListener(e -> {
            Sobre v = new Sobre (this);
            v.setVisible(true);
        });
    }
}