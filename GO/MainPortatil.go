package main

import (
	"fmt"
	"math/rand"
	"time"
)

type Computador struct {
	ram        int
	procesador string
	discoGB    int
}

type IEncenderApagar interface {
	encender()
	apagar()
}

type Portatil struct {
	Computador
	tamanoPulgadas float64
}

func NuevoPortatil() Portatil {
	return Portatil{
		Computador: Computador{
			ram:        8,
			procesador: "Intel celeron",
			discoGB:    256,
		},
		tamanoPulgadas: 14,
	}
}

func NuevoPortatilConDatos(tamano float64, procesador string, ram int, disco int) Portatil {
	return Portatil{
		Computador: Computador{
			ram:        ram,
			procesador: procesador,
			discoGB:    disco,
		},
		tamanoPulgadas: tamano,
	}
}

func NuevoPortatilCopia(p Portatil) Portatil {
	return Portatil{
		Computador: Computador{
			ram:        p.ram,
			procesador: p.procesador,
			discoGB:    p.discoGB,
		},
		tamanoPulgadas: p.tamanoPulgadas,
	}
}

func (p Portatil) componenteFaltante() {
	fmt.Println("Al portátil no le hace falta ningún componente.")
}

func (p Portatil) encender() {
	fmt.Println("El portátil ha sido encendido correctamente desde el botón!")
}

func (p Portatil) apagar() {
	rand.Seed(time.Now().UnixNano())
	opcion := rand.Intn(3) + 1

	switch opcion {
	case 1:
		fmt.Println("El portátil ha sido apagado mediante la opción del sistema operativo.")
	case 2:
		fmt.Println("El portátil ha sido apagado por mantener el botón pulsado.")
	case 3:
		fmt.Println("El portátil ha sido apagado por cerrar la pantalla.")
	}
}

func main() {
	portatil1 := NuevoPortatil()
	portatil2 := NuevoPortatilConDatos(15.6, "AMD Ryzen 5 5500U", 8, 256)
	portatil3 := NuevoPortatilCopia(portatil2)

	fmt.Println("Portátil 1:")
	portatil1.encender()
	portatil1.apagar()
	portatil1.componenteFaltante()

	fmt.Println("Portátil 2:")
	portatil2.encender()
	portatil2.apagar()
	portatil2.componenteFaltante()

	fmt.Println("Portátil 3:")
	portatil3.encender()
	portatil3.apagar()
	portatil3.componenteFaltante()
}
