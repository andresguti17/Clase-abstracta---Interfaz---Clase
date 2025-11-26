/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.company.actividad20112025;

/**
 *
 * @author DIEGO
 */
public class MainCuboRubik {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String[] colores = new String[] {"Blanco", "Amarillo", "Rojo", "Naranja", "Azul", "Verde"};
        CuboRubik cubo1 = new CuboRubik("Cubo de Rubik 3x3", "Media", 4000, 6, colores);
        CuboRubik cubo2 = new CuboRubik();
        CuboRubik cubo3 = new CuboRubik(cubo1);
        
        System.out.println("Cubo 1:");
        cubo1.desarmar();
        cubo1.armar();
        cubo1.metodoArmar(2);
        
        System.out.println("Cubo 2:");
        cubo2.desarmar();
        cubo2.armar();
        cubo2.metodoArmar(3);

        System.out.println("Cubo 3:");
        cubo3.desarmar();
        cubo3.armar();
        cubo3.metodoArmar(1);
    }
}

abstract class Rompecabezas {
    protected String nombre;
    protected String dificultad;
    protected int precio;
    
    
    abstract public void armar();
    abstract public void desarmar();
}

interface Isoluciones {
    public void metodoArmar(int opcion);
}

class CuboRubik extends Rompecabezas implements Isoluciones {
    private int caras;
    private String[] colores;
    
    public CuboRubik() {
        this.nombre = "Cubo de Rubik";
        this.dificultad = "Fácil";
        this.precio = 0;
        this.caras = 6;
        this.colores = new String[] {"Blanco", "Amarillo", "Rojo", "Naranja", "Azul", "Verde"};
    }
    public CuboRubik(String nombre, String dificultad, int precio, int caras, String[] colores) {
        this.nombre = nombre;
        this.dificultad = dificultad;
        this.precio = precio;
        this.caras = caras;
        this.colores = new String[caras];
    }
    public CuboRubik(CuboRubik cuboRubik) {
        this.nombre = cuboRubik.nombre;
        this.dificultad = cuboRubik.dificultad;
        this.precio = cuboRubik.precio;
        this.caras = cuboRubik.caras;
        this.colores = cuboRubik.colores;
    }
    
    @Override
    public void armar() {
        System.out.println("El cubo se ha armado correctamente!");
    }
    
    @Override
    public void desarmar() {
        System.out.println("El cubo se ha desarmado correctamente.");
    }
    
    @Override
    public void metodoArmar(int opcion) {
        switch (opcion) {
            case (1):
                System.out.println("Se va a usar el método Sencillo!");
                break;
            case (2):
                System.out.println("Se va a usar el método Friedrich!");
                break;
            case (3):
                System.out.println("Se va a usar el método Friedrich reducido!");
                break;
            default:
                System.out.println("Se va a usar el método Sencillo!");
        }
    }
}
