class Computador {
    constructor() {
        if (new.target === Computador) {
            throw new Error("No se puede instanciar una clase abstracta.");
        }
        this.ram = 0;
        this.procesador = "";
        this.discoGB = 0;
    }

    componenteFaltante() {
        throw new Error("Método abstracto.");
    }
}

// Las interfaces en JS no existen.
class Iencenderapagar {
    encender() {}
    apagar() {}
}

class Portatil extends Computador {
    constructor(tamañoPulgadas, procesador, ram, discoGB) {
        if (tamañoPulgadas instanceof Portatil) {
            super();
            this.tamañoPulgadas = tamañoPulgadas.tamañoPulgadas;
            this.procesador = tamañoPulgadas.procesador;
            this.ram = tamañoPulgadas.ram;
            this.discoGB = tamañoPulgadas.discoGB;
        } else {
            super();
            this.tamañoPulgadas = tamañoPulgadas ?? 14;
            this.procesador = procesador ?? "Intel celeron";
            this.ram = ram ?? 8;
            this.discoGB = discoGB ?? 256;
        }
    }

    componenteFaltante() {
        console.log("Al portátil no le hace falta ningún componente.");
    }

    encender() {
        console.log("El portátil ha sido encendido correctamente desde el botón!");
    }

    apagar() {
        const opcion = Math.floor(Math.random() * 3) + 1;

        switch (opcion) {
            case 1:
                console.log("El portátil ha sido apagado mediante la opción del sistema operativo.");
                break;
            case 2:
                console.log("El portátil ha sido apagado por mantener el botón pulsado.");
                break;
            case 3:
                console.log("El portátil ha sido apagado por cerrar la pantalla.");
                break;
        }
    }
}

const portatil1 = new Portatil();
const portatil2 = new Portatil(15.6, "AMD Ryzen 5 5500U", 8, 256);
const portatil3 = new Portatil(portatil2);

console.log("Portatil 1:");
portatil1.encender();
portatil1.apagar();
portatil1.componenteFaltante();

console.log("Gato 2:");
portatil2.encender();
portatil2.apagar();
portatil2.componenteFaltante();

console.log("Gato 3:");
portatil3.encender();
portatil3.apagar();
portatil3.componenteFaltante();