using System;

public class MainGato
{
    public static void Main(string[] args)
    {
        Gato gato1 = new Gato();
        Gato gato2 = new Gato("Félix", 5, "Naranja y Blanco");
        Gato gato3 = new Gato(gato2);

        Console.WriteLine("Gato 1:");
        gato1.hacerSonido();
        gato1.hacerEjercicio();

        Console.WriteLine("Gato 2:");
        gato2.hacerSonido();
        gato2.hacerEjercicio();

        Console.WriteLine("Gato 3:");
        gato3.hacerSonido();
        gato3.hacerEjercicio();
    }
}

abstract class Animal
{
    protected string nombre;
    protected int edadAños;

    public abstract void hacerSonido();
}

interface Iejercicio
{
    void hacerEjercicio();
}

class Gato : Animal, Iejercicio
{
    private string colores;

    public Gato()
    {
        nombre = "Tom";
        edadAños = 1;
        colores = "Blanco y Negro";
    }

    public Gato(string nombre, int edadAños, string colores)
    {
        this.nombre = nombre;
        this.edadAños = edadAños;
        this.colores = colores;
    }

    public Gato(Gato gato)
    {
        nombre = gato.nombre;
        edadAños = gato.edadAños;
        colores = gato.colores;
    }

    public override void hacerSonido()
    {
        Console.WriteLine("Miau!");
    }

    public void hacerEjercicio()
    {
        Console.WriteLine(nombre + " se ejercita corriendo!");
    }
}
