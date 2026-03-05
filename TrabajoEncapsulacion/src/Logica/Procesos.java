package Logica;

import Entidades.Estudiante;

public class Procesos {

    public double calcularPromedio(Estudiante e) {

        if(e.getNota1()<0 || e.getNota1()>5 ||
           e.getNota2()<0 || e.getNota2()>5 ||
           e.getNota3()<0 || e.getNota3()>5) {

            return -1;
        }

        return (e.getNota1() + e.getNota2() + e.getNota3()) / 3;
    }
}