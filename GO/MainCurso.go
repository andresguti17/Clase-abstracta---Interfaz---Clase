package com.company.actividad20112025;

public class MainCurso {

    public static void main(String[] args) {

        String[] listaEstudiantes = {"Juan", "María", "Pedro", "Luisa"};
        CursoIngles curso1 = new CursoIngles(40, 256789, listaEstudiantes);
        CursoIngles curso2 = new CursoIngles();
        CursoIngles curso3 = new CursoIngles(curso1);

        System.out.println("Curso 1:");
        curso1.consultarHoras();
        curso1.consultarFicha();
        curso1.metodologia();

        System.out.println("Curso 2:");
        curso2.consultarHoras();
        curso2.consultarFicha();
        curso2.metodologia();

        System.out.println("Curso 3:");
        curso3.consultarHoras();
        curso3.consultarFicha();
        curso3.metodologia();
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
        this.estudiantes = estudiantes.clone();
    }

    public CursoIngles(CursoIngles curso) {
        this.horas = curso.horas;
        this.ficha = curso.ficha;
        this.estudiantes = curso.estudiantes.clone();
    }

    @Override
    public void consultarHoras() {
        System.out.println("El curso dura " + horas + " horas.");
    }

    @Override
    public void consultarFicha() {
        System.out.println("Este curso es la ficha " + ficha + ".");
    }

    @Override
    public void metodologia() {
        System.out.println("La metodología de este curso es bastante didáctica.");
    }
}
