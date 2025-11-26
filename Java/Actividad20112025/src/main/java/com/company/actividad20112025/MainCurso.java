/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.company.actividad20112025;

/**
 *
 * @author DIEGO
 */
public class MainCurso {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String[] estudiantes = new String[] {"Andrés", "Juan", "Carlos"};
        CursoIngles cursoIngles1 = new CursoIngles();
        CursoIngles cursoIngles2 = new CursoIngles(48, 3145656, estudiantes);
        CursoIngles cursoIngles3 = new CursoIngles(cursoIngles2);
        
        System.out.println("Arquero 1:");
        cursoIngles1.consultarHoras();
        cursoIngles1.consultarFicha();
        cursoIngles1.metodologia();
        
        System.out.println("Arquero 2:");
        cursoIngles2.consultarHoras();
        cursoIngles2.consultarFicha();
        cursoIngles2.metodologia();
        
        System.out.println("Arquero 3:");
        cursoIngles3.consultarHoras();
        cursoIngles3.consultarFicha();
        cursoIngles3.metodologia();
    }
}

abstract class Curso {
    protected int horas;
    protected int ficha;
    
    abstract public void consultarHoras();
    abstract public void consultarFicha();
}

interface ImetodologiaAprendizaje {
    public void metodologia();
}

class CursoIngles extends Curso implements ImetodologiaAprendizaje {
    private String[] estudiantes;
    
    public CursoIngles() {
        this.horas = 0;
        this.ficha = 0;
        this.estudiantes = new String[0];
    }

    public CursoIngles(int horas, int ficha, String[] estudiantes) {
        this.horas = horas;
        this.ficha = ficha;
        this.estudiantes = estudiantes;
    }

    public CursoIngles(CursoIngles cursoIngles) {
        this.horas = cursoIngles.horas;
        this.ficha = cursoIngles.ficha;
        this.estudiantes = cursoIngles.estudiantes;
    }

    @Override
    public void consultarHoras() {
        System.out.println("El curso dura "+horas+" horas.");
    }

    @Override
    public void consultarFicha() {
        System.out.println("Este curso es la ficha "+ficha+".");
    }

    @Override
    public void metodologia() {
        System.out.println("La metodología de este curso es bastante didáctica.");
    }
    
    
}