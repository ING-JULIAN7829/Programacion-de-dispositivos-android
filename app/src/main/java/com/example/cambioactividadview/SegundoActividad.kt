package com.example.cambioactividadview

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SegundoActividad : AppCompatActivity(), View.OnClickListener {
    lateinit var tvMensaje: TextView
    lateinit var btAceptar: Button
    lateinit var btCancelar: Button

    // Validaciones
    var usuario: String = "Julian"
    var contrasena: String = "123456"

    // Datos de vista 1
    var reUser: String = ""
    var rePass: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segunda_actividad)

        // Datos recibidos
        reUser = intent.extras?.getString("usuario").orEmpty()
        rePass = intent.extras?.getString("contrasena").orEmpty()

        // Selectores
        tvMensaje = findViewById(R.id.textViewMensaje)
        btAceptar = findViewById(R.id.btAceptar)
        btCancelar= findViewById(R.id.btCancelar)
        val sMensaje = reUser + "\n" + rePass
        tvMensaje.text = sMensaje

        // Eventos
        btAceptar.setOnClickListener(this)
    btCancelar.setOnClickListener(this)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onClick(p0: View?) {
        when(p0?.id) {
             R.id.btAceptar -> {
                 var logueado = "Usuario o contraseña incorrectos"
                 if (reUser == usuario && rePass == contrasena) {
                     logueado = "Usted se encuentra logueado correctamente"
                 }

                 val resultado = Intent()
                 resultado.putExtra("Logueado", logueado)
                 setResult(RESULT_OK, resultado)
                 finish()
             }
            R.id.btCancelar -> {
                var rechazado = "Acceso no permitido o cancelado"
                val resultado = Intent()
                resultado.putExtra("Logueado" , rechazado)
                setResult(RESULT_OK , resultado)
                finish()
            }
        }

    }
}
