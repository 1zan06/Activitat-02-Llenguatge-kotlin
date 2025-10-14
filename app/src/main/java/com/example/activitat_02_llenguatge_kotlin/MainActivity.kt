package com.example.activitat_02_llenguatge_kotlin

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        botDeSeguretat()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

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
            print("- $entreteniment")
        }
    }

    data class Persona (
        val name: String,
        val age: Int,
        val entreteniments: List<String>
    )
}