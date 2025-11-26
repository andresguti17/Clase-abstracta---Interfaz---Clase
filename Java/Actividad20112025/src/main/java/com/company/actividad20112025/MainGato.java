/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.company.actividad20112025;

/**
 *
 * @author DIEGO
 */
public class MainGato {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Gato gato1 = new Gato();
        Gato gato2 = new Gato("Félix", 5, "Naranja y Blanco");
        Gato gato3 = new Gato(gato2);
        
        System.out.println("Gato 1:");
        gato1.hacerSonido();
        gato1.hacerEjercicio();
        
        System.out.println("Gato 2:");
        gato2.hacerSonido();
        gato2.hacerEjercicio();
    
        System.out.println("Gato 3:");
        gato3.hacerSonido();
        gato3.hacerEjercicio();
    }
}

abstract class Animal {
    protected String nombre;
    protected int edadAños;
    
    abstract public void hacerSonido();
}

interface Iejercicio {
    public void hacerEjercicio();
}

class Gato extends Animal implements Iejercicio {
    private String colores;
    
    public Gato() {
        this.nombre = "Tom";
        this.edadAños = 1;
        this.colores = "Blanco y Negro";
    }
    public Gato(String nombre, int edadAños, String colores) {
        this.nombre = nombre;
        this.edadAños = edadAños;
        this.colores = colores;
    }
    public Gato(Gato gato) {
        this.nombre = gato.nombre;
        this.edadAños = gato.edadAños;
        this.colores = gato.colores;
    }

    @Override
    public void hacerSonido() {
        System.out.println("Miau!");
    }

    @Override
    public void hacerEjercicio() {
        System.out.println(nombre +" se ejercita corriendo!");
    }
}