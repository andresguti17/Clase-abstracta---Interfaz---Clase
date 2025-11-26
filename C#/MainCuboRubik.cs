using System;

public class MainCuboRubik
{
    public static void Main(string[] args)
    {
        string[] colores = new string[] { "Blanco", "Amarillo", "Rojo", "Naranja", "Azul", "Verde" };
        CuboRubik cubo1 = new CuboRubik("Cubo de Rubik 3x3", "Media", 4000, 6, colores);
        CuboRubik cubo2 = new CuboRubik();
        CuboRubik cubo3 = new CuboRubik(cubo1);

        Console.WriteLine("Cubo 1:");
        cubo1.desarmar();
        cubo1.armar();
        cubo1.metodoArmar(2);

        Console.WriteLine("Cubo 2:");
        cubo2.desarmar();
        cubo2.armar();
        cubo2.metodoArmar(3);

        Console.WriteLine("Cubo 3:");
        cubo3.desarmar();
        cubo3.armar();
        cubo3.metodoArmar(1);
    }
}

abstract class Rompecabezas
{
    protected string nombre;
    protected string dificultad;
    protected int precio;

    public abstract void armar();
    public abstract void desarmar();
}

interface Isoluciones
{
    void metodoArmar(int opcion);
}

class CuboRubik : Rompecabezas, Isoluciones
{
    private int caras;
    private string[] colores;

    public CuboRubik()
    {
        nombre = "Cubo de Rubik";
        dificultad = "Fácil";
        precio = 0;
        caras = 6;
        colores = new string[] { "Blanco", "Amarillo", "Rojo", "Naranja", "Azul", "Verde" };
    }

    public CuboRubik(string nombre, string dificultad, int precio, int caras, string[] colores)
    {
        this.nombre = nombre;
        this.dificultad = dificultad;
        this.precio = precio;
        this.caras = caras;
        this.colores = new string[caras];
    }

    public CuboRubik(CuboRubik cuboRubik)
    {
        nombre = cuboRubik.nombre;
        dificultad = cuboRubik.dificultad;
        precio = cuboRubik.precio;
        caras = cuboRubik.caras;
        colores = cuboRubik.colores;
    }

    public override void armar()
    {
        Console.WriteLine("El cubo se ha armado correctamente!");
    }

    public override void desarmar()
    {
        Console.WriteLine("El cubo se ha desarmado correctamente.");
    }

    public void metodoArmar(int opcion)
    {
        switch (opcion)
        {
            case 1:
                Console.WriteLine("Se va a usar el método Sencillo!");
                break;
            case 2:
                Console.WriteLine("Se va a usar el método Friedrich!");
                break;
            case 3:
                Console.WriteLine("Se va a usar el método Friedrich reducido!");
                break;
            default:
                Console.WriteLine("Se va a usar el método Sencillo!");
                break;
        }
    }
}
