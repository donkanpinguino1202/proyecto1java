package Gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Modelo.Datos;
import Entidades.Estudiante;

public class Consultar extends JDialog {

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public Consultar(JFrame parent, Datos modelo) {

        super(parent, true);

        setTitle("Lista de Estudiantes");
        setSize(800,300);
        setLocationRelativeTo(parent);

        String[] columnas = {
            "Documento",
            "Nombre",
            "Materia",
            "Nota1",
            "Nota2",
            "Nota3",
            "Promedio",
            "Estado"
        };

        modeloTabla = new DefaultTableModel(columnas, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };

        tabla = new JTable(modeloTabla);

        for(Estudiante e : modelo.getLista()){
            Object[] fila = {
                e.getDocumento(),
                e.getNombre(),
                e.getMateria(),
                e.getNota1(),
                e.getNota2(),
                e.getNota3(),
                e.getPromedio(),
                e.getEstado()
            };
            modeloTabla.addRow(fila);
        }

        add(new JScrollPane(tabla));
    }
}