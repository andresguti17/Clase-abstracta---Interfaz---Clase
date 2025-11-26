/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.company.actividad20112025;

/**
 *
 * @author DIEGO
 */
public class MainPortatil {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Portatil portatil1 = new Portatil();
        Portatil portatil2 = new Portatil(15.6, "AMD Ryzen 5 5500U", 8, 256);
        Portatil portatil3 = new Portatil(portatil2);
        
        System.out.println("Portatil 1:");
        portatil1.encender();
        portatil1.apagar();
        portatil1.componenteFaltante();
        
        System.out.println("Gato 2:");
        portatil2.encender();
        portatil2.apagar();
        portatil2.componenteFaltante();
        
        System.out.println("Gato 3:");
        portatil3.encender();
        portatil3.apagar();
        portatil3.componenteFaltante();
    }
}

abstract class Computador {
    protected int ram;
    protected String procesador;
    protected int discoGB;
    
    abstract public void componenteFaltante();
}

interface Iencenderapagar {
    public void encender();
    public void apagar();
}

class Portatil extends Computador implements Iencenderapagar {
    private double tamañoPulgadas;
    
    public Portatil() {
        this.tamañoPulgadas = 14;
        this.procesador = "Intel celeron";
        this.ram = 8;
        this.discoGB = 256;
    }
    public Portatil(double tamañoPulgadas, String procesador, int ram, int discoGB) {
        this.tamañoPulgadas = tamañoPulgadas;
        this.procesador = procesador;
        this.ram = ram;
        this.discoGB = discoGB;
    }
    public Portatil(Portatil portatil) {
        this.tamañoPulgadas = portatil.tamañoPulgadas;
        this.procesador = portatil.procesador;
        this.ram = portatil.ram;
        this.discoGB = portatil.discoGB;
    }

    @Override
    public void componenteFaltante() {
        System.out.println("Al portátil no le hace falta ningún componente.");
    }

    @Override
    public void encender() {
        System.out.println("El portátil ha sido encendido correctamente desde el botón!");
    }

    @Override
    public void apagar() {
        int opcion = (int) (Math.random() * 3) + 1;
        
        switch (opcion) {
            case (1):
                System.out.println("El portátil ha sido apagado mediante la opción del sistema operativo.");
                break;
            case (2):
                System.out.println("El portátil ha sido apagado por mantener el botón pulsado.");
                break;
            case (3):
                System.out.println("El portátil ha sido apagado por cerrar la pantalla.");
                break;
        }
    }
    
    
}