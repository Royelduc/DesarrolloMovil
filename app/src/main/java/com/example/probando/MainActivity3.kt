package com.example.probando

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Calendar

class MainActivity3 : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etApellido: EditText
    private lateinit var tvFechaNacimiento: TextView
    private lateinit var btnFecha: Button
    private lateinit var btnGuardar: Button

    private var fechaSeleccionada: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)

        // inicializamos variables de UI
        etNombre = findViewById(R.id.etNombre)
        etApellido = findViewById(R.id.etApellido)
        tvFechaNacimiento = findViewById(R.id.tvFechaNacimiento)
        btnFecha = findViewById(R.id.btnFecha)
        btnGuardar = findViewById(R.id.btnGuardar)

        // listener para datepicker
        btnFecha.setOnClickListener {
            val calendario = Calendar.getInstance()
            val y = calendario.get(Calendar.YEAR)
            val m = calendario.get(Calendar.MONTH)
            val d = calendario.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(this, { _, yy, mm, dd ->
                fechaSeleccionada = "$dd/${mm + 1}/$yy"
                tvFechaNacimiento.text = fechaSeleccionada
            }, y, m, d).show()
        }

        // listener para guardar
        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val apellido = etApellido.text.toString().trim()

            val datosUsuario = "Nombre: $nombre, Apellido: $apellido, Fecha: $fechaSeleccionada"
            Toast.makeText(this, datosUsuario, Toast.LENGTH_LONG).show()
        }

        // esto lo agrega tu plantilla por defecto (lo puedes dejar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}