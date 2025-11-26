class Animal {
    constructor() {
        if (new.target === Animal) {
            throw new Error("No se puede instanciar una clase abstracta.");
        }
        this.nombre = "";
        this.edadAños = 0;
    }

    hacerSonido() {
        throw new Error("Método abstracto.");
    }
}

// Las interfaces en JS no existen.
class Iejercicio {
    hacerEjercicio() {}
}

class Gato extends Animal {
    constructor(nombre, edadAños, colores) {
        if (nombre instanceof Gato) {
            super();
            this.nombre = nombre.nombre;
            this.edadAños = nombre.edadAños;
            this.colores = nombre.colores;
        } else {
            super();
            this.nombre = nombre ?? "Tom";
            this.edadAños = edadAños ?? 1;
            this.colores = colores ?? "Blanco y Negro";
        }
    }

    hacerSonido() {
        console.log("Miau!");
    }

    hacerEjercicio() {
        console.log(this.nombre + " se ejercita corriendo!");
    }
}

const gato1 = new Gato();
const gato2 = new Gato("Félix", 5, "Naranja y Blanco");
const gato3 = new Gato(gato2);

console.log("Gato 1:");
gato1.hacerSonido();
gato1.hacerEjercicio();

console.log("Gato 2:");
gato2.hacerSonido();
gato2.hacerEjercicio();

console.log("Gato 3:");
gato3.hacerSonido();
gato3.hacerEjercicio();
