package com.example.android1

import android.os.Bundle
import android.text.method.ScrollingMovementMethod
import androidx.appcompat.app.AppCompatActivity
import com.example.android1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvSalida.movementMethod = ScrollingMovementMethod()

        binding.btnTodos.setOnClickListener {
            val dia = binding.etDia.text.toString().toIntOrNull() ?: 3
            mostrarResultado(EjerciciosRunner.ejecutarTodos(dia))
        }
        binding.btnEj1.setOnClickListener { mostrarResultado(EjerciciosRunner.ejecutarEjercicio1()) }
        binding.btnEj2.setOnClickListener { mostrarResultado(EjerciciosRunner.ejecutarEjercicio2()) }
        binding.btnEj3.setOnClickListener { mostrarResultado(EjerciciosRunner.ejecutarEjercicio3()) }
        binding.btnEj4.setOnClickListener { mostrarResultado(EjerciciosRunner.ejecutarEjercicio4()) }
        binding.btnEj5.setOnClickListener { mostrarResultado(EjerciciosRunner.ejecutarEjercicio5()) }
        binding.btnEj6.setOnClickListener { mostrarResultado(EjerciciosRunner.ejecutarEjercicio6()) }
        binding.btnEj7.setOnClickListener { mostrarResultado(EjerciciosRunner.ejecutarEjercicio7()) }
        binding.btnEj8.setOnClickListener {
            val dia = binding.etDia.text.toString().toIntOrNull() ?: -1
            mostrarResultado(EjerciciosRunner.ejecutarEjercicio8(dia))
        }
        binding.btnEj9.setOnClickListener { mostrarResultado(EjerciciosRunner.ejecutarEjercicio9()) }
        binding.btnEj10.setOnClickListener { mostrarResultado(EjerciciosRunner.ejecutarEjercicio10()) }
    }

    private fun mostrarResultado(texto: String) {
        binding.tvSalida.text = texto
        binding.tvSalida.scrollTo(0, 0)
    }
}
