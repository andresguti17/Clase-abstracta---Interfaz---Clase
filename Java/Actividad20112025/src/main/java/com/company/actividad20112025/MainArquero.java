/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.company.actividad20112025;

/**
 *
 * @author DIEGO
 */
public class MainArquero {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Arquero arquero1 = new Arquero();
        Arquero arquero2 = new Arquero(16, "F.C. Bayern Munich", "Manuel Neuer", 1.93, "Naranjas");
        Arquero arquero3 = new Arquero(arquero2);
        
        System.out.println("Arquero 1:");
        arquero1.defender();
        arquero1.atacar();
        arquero1.atajar();
        arquero1.sacar();
        
        System.out.println("Arquero 2:");
        arquero2.defender();
        arquero2.atacar();
        arquero2.atajar();
        arquero2.sacar();
        
        System.out.println("Arquero 3:");
        arquero3.defender();
        arquero3.atacar();
        arquero3.atajar();
        arquero3.sacar();
    }
}

abstract class Jugador {
    protected int añosCarrera;
    protected String club;
    protected String nombre;
    protected double altura;
    
    abstract public void defender();
    abstract public void atacar();
}

interface Ifunciones {
    public void atajar();
    public void sacar();
}

class Arquero extends Jugador implements Ifunciones {
    private String colorGuantes;
    
    public Arquero() {
        this.añosCarrera = 0;
        this.club = "";
        this.nombre = "";
        this.altura = 0;
        this.colorGuantes = "";
    }
    public Arquero(int añosCarrera, String club, String nombre, double altura, String colorGuantes) {
        this.añosCarrera = añosCarrera;
        this.club = club;
        this.nombre = nombre;
        this.altura = altura;
        this.colorGuantes = colorGuantes;
    }
    public Arquero(Arquero arquero) {
        this.añosCarrera = arquero.añosCarrera;
        this.club = arquero.club;
        this.nombre = arquero.nombre;
        this.altura = arquero.altura;
        this.colorGuantes = arquero.colorGuantes;
    }

    @Override
    public void defender() {
        int opcion = (int) (Math.random() * 3) + 1;
        
        switch (opcion) {
            case (1):
                System.out.println(nombre +" ha defendido con los pies.");
                break;
            case (2):
                System.out.println(nombre +" ha defendido con las manos.");
                break;
            case (3):
                System.out.println(nombre +" ha defendido haciendo tiempo.");
                break;
        }
    }

    @Override
    public void atacar() {
        int opcion = (int) (Math.random() * 3) + 1;
        
        switch (opcion) {
            case (1):
                System.out.println(nombre +" ha atacado con los pies.");
                break;
            case (2):
                System.out.println(nombre +" ha atacado con las manos a corta distancia.");
                break;
            case (3):
                System.out.println(nombre +" ha atacado con las manos a larga.");
                break;
        }
    }

    @Override
    public void atajar() {
        int opcion = (int) (Math.random() * 2) + 1;
        
        switch (opcion) {
            case (1):
                System.out.println(nombre +" ha atajado con las manos.");
                break;
            case (2):
                System.out.println(nombre +" ha defendido con los pies.");
                break;
        }
    }

    @Override
    public void sacar() {
        System.out.println(nombre +" ha sacado correctamente con los pies.");
    }
}