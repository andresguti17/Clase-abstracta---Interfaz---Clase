using System;

public class MainPortatil
{
    public static void Main(string[] args)
    {
        Portatil portatil1 = new Portatil();
        Portatil portatil2 = new Portatil(15.6, "AMD Ryzen 5 5500U", 8, 256);
        Portatil portatil3 = new Portatil(portatil2);

        Console.WriteLine("Portatil 1:");
        portatil1.encender();
        portatil1.apagar();
        portatil1.componenteFaltante();

        Console.WriteLine("Portatil 2:");
        portatil2.encender();
        portatil2.apagar();
        portatil2.componenteFaltante();

        Console.WriteLine("Portatil 3:");
        portatil3.encender();
        portatil3.apagar();
        portatil3.componenteFaltante();
    }
}

abstract class Computador
{
    protected int ram;
    protected string procesador;
    protected int discoGB;

    public abstract void componenteFaltante();
}

interface Iencenderapagar
{
    void encender();
    void apagar();
}

class Portatil : Computador, Iencenderapagar
{
    private double tamañoPulgadas;

    public Portatil()
    {
        tamañoPulgadas = 14;
        procesador = "Intel celeron";
        ram = 8;
        discoGB = 256;
    }

    public Portatil(double tamañoPulgadas, string procesador, int ram, int discoGB)
    {
        this.tamañoPulgadas = tamañoPulgadas;
        this.procesador = procesador;
        this.ram = ram;
        this.discoGB = discoGB;
    }

    public Portatil(Portatil portatil)
    {
        tamañoPulgadas = portatil.tamañoPulgadas;
        procesador = portatil.procesador;
        ram = portatil.ram;
        discoGB = portatil.discoGB;
    }

    public override void componenteFaltante()
    {
        Console.WriteLine("Al portátil no le hace falta ningún componente.");
    }

    public void encender()
    {
        Console.WriteLine("El portátil ha sido encendido correctamente desde el botón!");
    }

    public void apagar()
    {
        Random rnd = new Random();
        int opcion = rnd.Next(1, 4);

        switch (opcion)
        {
            case 1:
                Console.WriteLine("El portátil ha sido apagado mediante la opción del sistema operativo.");
                break;
            case 2:
                Console.WriteLine("El portátil ha sido apagado por mantener el botón pulsado.");
                break;
            case 3:
                Console.WriteLine("El portátil ha sido apagado por cerrar la pantalla.");
                break;
        }
    }
}
