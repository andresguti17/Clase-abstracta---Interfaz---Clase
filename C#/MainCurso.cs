using System;

public class MainCurso
{
    public static void Main(string[] args)
    {
    }
}

abstract class Curso
{
    protected int horas;
    protected int ficha;

    public abstract void consultarHoras();
    public abstract void consultarFicha();
}

interface ImetodologiaAprendizaje
{
    void metodologia();
}

class CursoIngles : Curso, ImetodologiaAprendizaje
{
    private string[] estudiantes;

    public CursoIngles()
    {
        horas = 0;
        ficha = 0;
    }

    public override void consultarHoras()
    {
        Console.WriteLine("El curso dura " + horas + " horas.");
    }

    public override void consultarFicha()
    {
        Console.WriteLine("Este curso es la ficha " + ficha + ".");
    }

    public void metodologia()
    {
        Console.WriteLine("La metodología de este curso es bastante didáctica.");
    }
}
