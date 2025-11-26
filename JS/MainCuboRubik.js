class Rompecabezas {
    constructor() {
        if (new.target === Rompecabezas) {
            throw new Error("No se puede instanciar una clase abstracta.");
        }
        this.nombre = "";
        this.dificultad = "";
        this.precio = 0;
    }

    armar() {
        throw new Error("Método abstracto.");
    }

    desarmar() {
        throw new Error("Método abstracto.");
    }
}

// Las interfaces en JS no existen.
class Isoluciones {
    metodoArmar(opcion) {}
}

class CuboRubik extends Rompecabezas {
    constructor(nombre, dificultad, precio, caras, colores) {
        super();
        if (nombre === undefined) {
            this.nombre = "Cubo de Rubik";
            this.dificultad = "Fácil";
            this.precio = 0;
            this.caras = 6;
            this.colores = ["Blanco", "Amarillo", "Rojo", "Naranja", "Azul", "Verde"];
        } else if (nombre instanceof CuboRubik) {
            this.nombre = nombre.nombre;
            this.dificultad = nombre.dificultad;
            this.precio = nombre.precio;
            this.caras = nombre.caras;
            this.colores = nombre.colores;
        } else {
            this.nombre = nombre;
            this.dificultad = dificultad;
            this.precio = precio;
            this.caras = caras;
            this.colores = new Array(caras);
        }
    }

    armar() {
        console.log("El cubo se ha armado correctamente!");
    }

    desarmar() {
        console.log("El cubo se ha desarmado correctamente.");
    }

    metodoArmar(opcion) {
        switch (opcion) {
            case 1:
                console.log("Se va a usar el método Sencillo!");
                break;
            case 2:
                console.log("Se va a usar el método Friedrich!");
                break;
            case 3:
                console.log("Se va a usar el método Friedrich reducido!");
                break;
            default:
                console.log("Se va a usar el método Sencillo!");
        }
    }
}


const colores = ["Blanco", "Amarillo", "Rojo", "Naranja", "Azul", "Verde"];
const cubo1 = new CuboRubik("Cubo de Rubik 3x3", "Media", 4000, 6, colores);
const cubo2 = new CuboRubik();
const cubo3 = new CuboRubik(cubo1);

console.log("Cubo 1:");
cubo1.desarmar();
cubo1.armar();
cubo1.metodoArmar(2);

console.log("Cubo 2:");
cubo2.desarmar();
cubo2.armar();
cubo2.metodoArmar(3);

console.log("Cubo 3:");
cubo3.desarmar();
cubo3.armar();
cubo3.metodoArmar(1);

