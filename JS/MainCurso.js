class Curso {
    constructor() {
        if (new.target === Curso) {
            throw new Error("No se puede instanciar una clase abstracta.");
        }
        this.horas = 0;
        this.ficha = 0;
    }

    consultarHoras() {
        throw new Error("Método abstracto.");
    }

    consultarFicha() {
        throw new Error("Método abstracto.");
    }
}

// Las interfaces en JS no existen.
class ImetodologiaAprendizaje {
    metodologia() {}
}

class CursoIngles extends Curso {
    constructor() {
        super();
        this.estudiantes = [];
    }

    consultarHoras() {
        console.log("El curso dura " + this.horas + " horas.");
    }

    consultarFicha() {
        console.log("Este curso es la ficha " + this.ficha + ".");
    }

    metodologia() {
        console.log("La metodología de este curso es bastante didáctica.");
    }
}
