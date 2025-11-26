package main

import (
	"fmt"
	"math/rand"
	"time"
)

func main() {
	rand.Seed(time.Now().UnixNano())

	arquero1 := NewArquero()
	arquero2 := NewArqueroParam(16, "F.C. Bayern Munich", "Manuel Neuer", 1.93, "Naranjas")
	arquero3 := NewArqueroCopy(arquero2)

	fmt.Println("Arquero 1:")
	arquero1.Defender()
	arquero1.Atacar()
	arquero1.Atajar()
	arquero1.Sacar()

	fmt.Println("Arquero 2:")
	arquero2.Defender()
	arquero2.Atacar()
	arquero2.Atajar()
	arquero2.Sacar()

	fmt.Println("Arquero 3:")
	arquero3.Defender()
	arquero3.Atacar()
	arquero3.Atajar()
	arquero3.Sacar()
}

type Jugador struct {
	añosCarrera int
	club        string
	nombre      string
	altura      float64
}

type Ifunciones interface {
	Atajar()
	Sacar()
}

type Arquero struct {
	Jugador
	colorGuantes string
}

func NewArquero() *Arquero {
	return &Arquero{
		Jugador: Jugador{
			añosCarrera: 0,
			club:        "",
			nombre:      "",
			altura:      0,
		},
		colorGuantes: "",
	}
}

func NewArqueroParam(añosCarrera int, club, nombre string, altura float64, colorGuantes string) *Arquero {
	return &Arquero{
		Jugador: Jugador{
			añosCarrera: añosCarrera,
			club:        club,
			nombre:      nombre,
			altura:      altura,
		},
		colorGuantes: colorGuantes,
	}
}

func NewArqueroCopy(a *Arquero) *Arquero {
	return &Arquero{
		Jugador: Jugador{
			añosCarrera: a.añosCarrera,
			club:        a.club,
			nombre:      a.nombre,
			altura:      a.altura,
		},
		colorGuantes: a.colorGuantes,
	}
}

func (a *Arquero) Defender() {
	opcion := rand.Intn(3) + 1

	switch opcion {
	case 1:
		fmt.Println(a.nombre, "ha defendido con los pies.")
	case 2:
		fmt.Println(a.nombre, "ha defendido con las manos.")
	case 3:
		fmt.Println(a.nombre, "ha defendido haciendo tiempo.")
	}
}

func (a *Arquero) Atacar() {
	opcion := rand.Intn(3) + 1

	switch opcion {
	case 1:
		fmt.Println(a.nombre, "ha atacado con los pies.")
	case 2:
		fmt.Println(a.nombre, "ha atacado con las manos a corta distancia.")
	case 3:
		fmt.Println(a.nombre, "ha atacado con las manos a larga.")
	}
}

func (a *Arquero) Atajar() {
	opcion := rand.Intn(2) + 1

	switch opcion {
	case 1:
		fmt.Println(a.nombre, "ha atajado con las manos.")
	case 2:
		fmt.Println(a.nombre, "ha defendido con los pies.")
	}
}

func (a *Arquero) Sacar() {
	fmt.Println(a.nombre, "ha sacado correctamente con los pies.")
}
