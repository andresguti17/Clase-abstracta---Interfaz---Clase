using System;

public class MainArquero
{
    public static void Main(string[] args)
    {
        Arquero arquero1 = new Arquero();
        Arquero arquero2 = new Arquero(16, "F.C. Bayern Munich", "Manuel Neuer", 1.93, "Naranjas");
        Arquero arquero3 = new Arquero(arquero2);

        Console.WriteLine("Arquero 1:");
        arquero1.defender();
        arquero1.atacar();
        arquero1.atajar();
        arquero1.sacar();

        Console.WriteLine("Arquero 2:");
        arquero2.defender();
        arquero2.atacar();
        arquero2.atajar();
        arquero2.sacar();

        Console.WriteLine("Arquero 3:");
        arquero3.defender();
        arquero3.atacar();
        arquero3.sacar();
    }
}

abstract class Jugador
{
    protected int añosCarrera;
    protected string club;
    protected string nombre;
    protected double altura;

    public abstract void defender();
    public abstract void atacar();
}

interface Ifunciones
{
    void atajar();
    void sacar();
}

class Arquero : Jugador, Ifunciones
{
    private string colorGuantes;
    private static Random rnd = new Random();

    public Arquero()
    {
        añosCarrera = 0;
        club = "";
        nombre = "";
        altura = 0;
        colorGuantes = "";
    }

    public Arquero(int añosCarrera, string club, string nombre, double altura, string colorGuantes)
    {
        this.añosCarrera = añosCarrera;
        this.club = club;
        this.nombre = nombre;
        this.altura = altura;
        this.colorGuantes = colorGuantes;
    }

    public Arquero(Arquero arquero)
    {
        añosCarrera = arquero.añosCarrera;
        club = arquero.club;
        nombre = arquero.nombre;
        altura = arquero.altura;
        colorGuantes = arquero.colorGuantes;
    }

    public override void defender()
    {
        int opcion = rnd.Next(1, 4);

        switch (opcion)
        {
            case 1:
                Console.WriteLine($"{nombre} ha defendido con los pies.");
                break;
            case 2:
                Console.WriteLine($"{nombre} ha defendido con las manos.");
                break;
            case 3:
                Console.WriteLine($"{nombre} ha defendido haciendo tiempo.");
                break;
        }
    }

    public override void atacar()
    {
        int opcion = rnd.Next(1, 4);

        switch (opcion)
        {
            case 1:
                Console.WriteLine($"{nombre} ha atacado con los pies.");
                break;
            case 2:
                Console.WriteLine($"{nombre} ha atacado con las manos a corta distancia.");
                break;
            case 3:
                Console.WriteLine($"{nombre} ha atacado con las manos a larga.");
                break;
        }
    }

    public void atajar()
    {
        int opcion = rnd.Next(1, 3);

        switch (opcion)
        {
            case 1:
                Console.WriteLine($"{nombre} ha atajado con las manos.");
                break;
            case 2:
                Console.WriteLine($"{nombre} ha defendido con los pies.");
                break;
        }
    }

    public void sacar()
    {
        Console.WriteLine($"{nombre} ha sacado correctamente con los pies.");
    }
}
