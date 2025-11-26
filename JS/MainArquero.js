class Jugador {
    constructor() {
        this.añosCarrera = 0;
        this.club = "";
        this.nombre = "";
        this.altura = 0;
    }

    defender() {}
    atacar() {}
}

// Las interfaces en JS no existen.
class Ifunciones {
    atajar() {}
    sacar() {}
}

class Arquero extends Jugador {
    constructor(añosCarrera, club, nombre, altura, colorGuantes) {
        super();
        if (arguments.length === 0) {
            this.añosCarrera = 0;
            this.club = "";
            this.nombre = "";
            this.altura = 0;
            this.colorGuantes = "";
        } else if (arguments.length === 1 && añosCarrera instanceof Arquero) {
            const arquero = añosCarrera;
            this.añosCarrera = arquero.añosCarrera;
            this.club = arquero.club;
            this.nombre = arquero.nombre;
            this.altura = arquero.altura;
            this.colorGuantes = arquero.colorGuantes;
        } else {
            this.añosCarrera = añosCarrera;
            this.club = club;
            this.nombre = nombre;
            this.altura = altura;
            this.colorGuantes = colorGuantes;
        }
    }

    defender() {
        const opcion = Math.floor(Math.random() * 3) + 1;

        switch (opcion) {
            case 1:
                console.log(`${this.nombre} ha defendido con los pies.`);
                break;
            case 2:
                console.log(`${this.nombre} ha defendido con las manos.`);
                break;
            case 3:
                console.log(`${this.nombre} ha defendido haciendo tiempo.`);
                break;
        }
    }

    atacar() {
        const opcion = Math.floor(Math.random() * 3) + 1;

        switch (opcion) {
            case 1:
                console.log(`${this.nombre} ha atacado con los pies.`);
                break;
            case 2:
                console.log(`${this.nombre} ha atacado con las manos a corta distancia.`);
                break;
            case 3:
                console.log(`${this.nombre} ha atacado con las manos a larga.`);
                break;
        }
    }

    atajar() {
        const opcion = Math.floor(Math.random() * 2) + 1;

        switch (opcion) {
            case 1:
                console.log(`${this.nombre} ha atajado con las manos.`);
                break;
            case 2:
                console.log(`${this.nombre} ha defendido con los pies.`);
                break;
        }
    }

    sacar() {
        console.log(`${this.nombre} ha sacado correctamente con los pies.`);
    }
}

const arquero1 = new Arquero();
const arquero2 = new Arquero(16, "F.C. Bayern Munich", "Manuel Neuer", 1.93, "Naranjas");
const arquero3 = new Arquero(arquero2);

console.log("Arquero 1:");
arquero1.defender();
arquero1.atacar();
arquero1.atajar();
arquero1.sacar();

console.log("Arquero 2:");
arquero2.defender();
arquero2.atacar();
arquero2.atajar();
arquero2.sacar();

console.log("Arquero 3:");
arquero3.defender();
arquero3.atacar();
arquero3.atajar();
arquero3.sacar();
