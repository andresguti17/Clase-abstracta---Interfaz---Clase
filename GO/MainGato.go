package main

import (
	"fmt"
)

type Animal struct {
	nombre   string
	edadAños int
}

type Iejercicio interface {
	hacerEjercicio()
}

type Gato struct {
	Animal
	colores string
}

func NuevoGato() Gato {
	return Gato{
		Animal: Animal{
			nombre:   "Tom",
			edadAños: 1,
		},
		colores: "Blanco y Negro",
	}
}

func NuevoGatoConDatos(nombre string, edad int, colores string) Gato {
	return Gato{
		Animal: Animal{
			nombre:   nombre,
			edadAños: edad,
		},
		colores: colores,
	}
}

func NuevoGatoCopia(g Gato) Gato {
	return Gato{
		Animal: Animal{
			nombre:   g.nombre,
			edadAños: g.edadAños,
		},
		colores: g.colores,
	}
}

func (g Gato) hacerSonido() {
	fmt.Println("Miau!")
}

func (g Gato) hacerEjercicio() {
	fmt.Println(g.nombre + " se ejercita corriendo!")
}

func main() {
	gato1 := NuevoGato()
	gato2 := NuevoGatoConDatos("Félix", 5, "Naranja y Blanco")
	gato3 := NuevoGatoCopia(gato2)

	fmt.Println("Gato 1:")
	gato1.hacerSonido()
	gato1.hacerEjercicio()

	fmt.Println("Gato 2:")
	gato2.hacerSonido()
	gato2.hacerEjercicio()

	fmt.Println("Gato 3:")
	gato3.hacerSonido()
	gato3.hacerEjercicio()
}
