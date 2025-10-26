package com.example.holamundovalidacion

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextNombre = findViewById<EditText>(R.id.editTextNombre)
        val btnSaludar = findViewById<Button>(R.id.btnSaludar)
        val textViewSaludo = findViewById<TextView>(R.id.textViewSaludo)

        btnSaludar.setOnClickListener {
            val nombre = editTextNombre.text.toString().trim()

            // 🔍 Validación: campo vacío
            if (nombre.isEmpty()) {
                // Mostrar error visual
                editTextNombre.error = "Por favor ingresa tu nombre"
                // También se puede mostrar un mensaje Toast
                Toast.makeText(this, "El campo no puede estar vacío", Toast.LENGTH_SHORT).show()
                textViewSaludo.text = ""
            } else {
                // Si el campo tiene texto, mostrar saludo
                textViewSaludo.text = "¡Hola, bienvenido $nombre!"
            }
        }
    }
}