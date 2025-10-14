package com.example.activitat_02_llenguatge_kotlin

private fun botDeSeguretat() {
    val miPersona = Persona(
        name = "Izan",
        age = 18,
        entreteniments = listOf("Boxeo", "Videojocs", "Fútbol")
    )

    if (miPersona.name != "Izan") {
        println("Error: El nom no és correcte")
        return
    } else {
        println("Correcte: El nom és el vàlid")
    }

    if (miPersona.age < 18 && miPersona.age >= 0) {
        println("Accés denegat: Ets menor d'edat")
    } else if (miPersona.age > 64 && miPersona.age < 101) {
        println("Accés denegat: Ets massa gran")
    } else if (miPersona.age >= 18 && miPersona.age <=64) {
        println("Èxit: L'edat és correcte")
    } else {
        println("Error: Edat incorrecte")
    }

    println("Els teus entreteniments son:")
    for (entreteniment in miPersona.entreteniments) {
        println("- $entreteniment")
    }
}

data class Persona (
    val name: String,
    val age: Int,
    val entreteniments: List<String>
)





fun main() {
    botDeSeguretat()
}