package com.fga.barquitos
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import android.graphics.Color
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    private lateinit var contenedorBarcos: ContenedorBarcos
    private var intentos = 0
    private var dificultad = 0
    private var numBarcos = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnIniciar = findViewById<Button>(R.id.btnIniciar)
        val btnDisparar = findViewById<Button>(R.id.btnDisparar)
        val etDificultad = findViewById<EditText>(R.id.etDificultad)
        val etBarcos = findViewById<EditText>(R.id.etBarcos)
        val etFila = findViewById<EditText>(R.id.etFila)
        val etColumna = findViewById<EditText>(R.id.etColumna)
        val tvEstado = findViewById<TextView>(R.id.tvEstado)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnIniciar.setOnClickListener {
            try {
                dificultad = etDificultad.text.toString().toInt()
                numBarcos = etBarcos.text.toString().toInt()

                if (dificultad < 3 || dificultad > 100) {
                    Toast.makeText(this, "Dificultad debe ser entre 3-100", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (numBarcos < 1 || numBarcos > 5) {
                    Toast.makeText(this, "Barcos debe ser entre 1-5", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                contenedorBarcos = ContenedorBarcos()

                for (i in 1..numBarcos) {
                    val fila = Random.nextInt(dificultad) + 1
                    val columna = Random.nextInt(dificultad) + 1
                    contenedorBarcos.agregarBarco(fila, columna)
                }

                //Mensaje que sirve de qe el juego se ah iniciado
                intentos = 0
                btnDisparar.isEnabled = true
                tvEstado.text = "Juego iniciado! Tablero: $dificultad x $dificultad - Barcos: $numBarcos"
                tvResultado.text = ""
                etFila.text.clear()
                etColumna.text.clear()

            } catch (e: Exception) {
                Toast.makeText(this, "Error en los datos", Toast.LENGTH_SHORT).show()
            }
        }

        btnDisparar.setOnClickListener {
            try {
                val fila = etFila.text.toString().toInt()
                val columna = etColumna.text.toString().toInt()

                if (fila < 1 || fila > dificultad || columna < 1 || columna > dificultad) {
                    Toast.makeText(this, "Coordenadas fuera del tablero", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                intentos++

                if (contenedorBarcos.disparar(fila, columna)) {
                    tvResultado.text = "¡HUNDIDO! en ($fila, $columna)"
                    tvResultado.setTextColor(Color.GREEN)
                } else {
                    tvResultado.text = "AGUA en ($fila, $columna)"
                    tvResultado.setTextColor(Color.BLUE)
                }

                if (contenedorBarcos.todosHundidos()) {
                    tvEstado.text = "¡FIN DEL JUEGO!"
                    tvResultado.text = "Hundiste todos los barcos en $intentos intentos"
                    btnDisparar.isEnabled = false
                    tvResultado.text = "¡GANASTE!"
                    tvResultado.setTextColor(Color.RED)
                }

                etFila.text.clear()
                etColumna.text.clear()

            } catch (e: Exception) {
                Toast.makeText(this, "Error en coordenadas", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

