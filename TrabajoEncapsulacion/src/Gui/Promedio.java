package Gui;

import javax.swing.*;
import java.awt.*;
import Entidades.Estudiante;
import Modelo.Datos;

public class Promedio extends JDialog {

    private JTextField txtDoc, txtNombre, txtMateria, txtN1, txtN2, txtN3;
    private JLabel lblResultado;
    private Datos modelo;

    public Promedio(JFrame parent, Datos modelo) {

        super(parent, true);

        this.modelo = modelo;

        setTitle("Registrar Estudiante");
        setSize(500,350);
        setLocationRelativeTo(parent);
        setLayout(null);

        addLabel("Documento:",30,30);
        txtDoc = addText(120,30);

        addLabel("Nombre:",30,60);
        txtNombre = addText(120,60);

        addLabel("Materia:",30,90);
        txtMateria = addText(120,90);

        addLabel("Nota1:",30,130);
        txtN1 = addText(120,130);

        addLabel("Nota2:",200,130);
        txtN2 = addText(260,130);

        addLabel("Nota3:",340,130);
        txtN3 = addText(400,130);

        JButton btnRegistrar = addButton("Registrar",40,200);
        JButton btnLimpiar = addButton("Limpiar",150,200);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(40,170,400,20);
        add(lblResultado);

        btnRegistrar.addActionListener(e -> calcular());
        btnLimpiar.addActionListener(e -> limpiar());
    }

    private void calcular() {

        limpiarColores();

        boolean error = false;

        JTextField[] campos = {txtDoc, txtNombre, txtMateria, txtN1, txtN2, txtN3};

        for(JTextField campo : campos){
            if(campo.getText().trim().isEmpty()){
                campo.setBackground(Color.PINK);
                error = true;
            }
        }

        if(error){
            JOptionPane.showMessageDialog(this,"campos vacios");
            return;
        }

        try {

            double n1 = Double.parseDouble(txtN1.getText());
            double n2 = Double.parseDouble(txtN2.getText());
            double n3 = Double.parseDouble(txtN3.getText());

            if(n1 < 0 || n1 > 5){ txtN1.setBackground(Color.PINK); error = true; }
            if(n2 < 0 || n2 > 5){ txtN2.setBackground(Color.PINK); error = true; }
            if(n3 < 0 || n3 > 5){ txtN3.setBackground(Color.PINK); error = true; }

            if(error){
                JOptionPane.showMessageDialog(this,"Las notas deben estar entre 0 y 5");
                return;
            }

            double promedio = (n1+n2+n3)/3;
            String estado;

            if(promedio > 3.5){
                estado = "Aprobado";
                lblResultado.setForeground(Color.BLUE);
            }
            else if(promedio >= 2.6){
                estado = "Puede recuperar";
                lblResultado.setForeground(Color.ORANGE);
            }
            else{
                estado = "Perdio";
                lblResultado.setForeground(Color.RED);
            }

            lblResultado.setText(estado + ": " + promedio);

            Estudiante e = new Estudiante();
            e.setDocumento(txtDoc.getText());
            e.setNombre(txtNombre.getText());
            e.setMateria(txtMateria.getText());
            e.setNota1(n1);
            e.setNota2(n2);
            e.setNota3(n3);
            e.setPromedio(promedio);
            e.setEstado(estado);

            boolean registrado = modelo.registrar(e);

            if(!registrado){
                JOptionPane.showMessageDialog(this,"El documento ya existe");
                return;
            }

            limpiar();

        } catch(NumberFormatException ex){

            txtN1.setBackground(Color.PINK);
            txtN2.setBackground(Color.PINK);
            txtN3.setBackground(Color.PINK);

            JOptionPane.showMessageDialog(this,"Las notas deben ser numericas");
        }
    }

    private void limpiar() {
        txtDoc.setText("");
        txtNombre.setText("");
        txtMateria.setText("");
        txtN1.setText("");
        txtN2.setText("");
        txtN3.setText("");
        limpiarColores();
        lblResultado.setText("Resultado:");
    }

    private void limpiarColores(){
        JTextField[] campos = {txtDoc, txtNombre, txtMateria, txtN1, txtN2, txtN3};
        for(JTextField campo : campos){
            campo.setBackground(Color.WHITE);
        }
        lblResultado.setForeground(Color.BLACK);
    }

    private void addLabel(String t,int x,int y){
        JLabel l = new JLabel(t);
        l.setBounds(x,y,100,20);
        add(l);
    }

    private JTextField addText(int x,int y){
        JTextField t = new JTextField();
        t.setBounds(x,y,80,20);
        add(t);
        return t;
    }

    private JButton addButton(String t,int x,int y){
        JButton b = new JButton(t);
        b.setBounds(x,y,90,25);
        add(b);
        return b;
    }
}