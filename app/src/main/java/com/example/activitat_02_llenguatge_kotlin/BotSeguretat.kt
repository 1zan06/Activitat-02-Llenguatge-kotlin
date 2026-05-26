package com.example.activitat_02_llenguatge_kotlin

fun botDeSeguretat() {

    val persona = Persona(
        name = "Izan Duarte Hidalgo",
        age = 25,
        entreteniments = listOf(
            "Boxeo",
            "Videojocs",
            "Música"
        )
    )
    val meuNom = "Izan Duarte Hidalgo"
    if (persona.name != meuNom) {
        println("ERROR: Accés denegat")
        return
    } else {
        println("Nom correcte")
    }
    when (persona.age) {
        in 0..17 -> {
            println("Menor d'edat")
            return
        }
        in 65..100 -> {
            println("Massa major")
            return
        }
        in 18..64 -> {
            println("Accés permès")
        }
        else -> {
            println("Edat incorrecta")
            return
        }
    }
    println("Entreteniments:")
    for (entreteniment in persona.entreteniments) {
        println("- $entreteniment")
    }
}