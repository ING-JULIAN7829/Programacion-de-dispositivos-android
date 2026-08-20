package com.example.cambioactividadview



import android.os.Bundle

import android.widget.TextView

import androidx.activity.enableEdgeToEdge

import androidx.appcompat.app.AppCompatActivity

import androidx.core.view.ViewCompat

import androidx.core.view.WindowInsetsCompat



class SegundaActividad : AppCompatActivity() {

    lateinit var tvMensaje: TextView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_segunda_actividad)

        tvMensaje=findViewById<TextView>(R.id.textViewMensaje)

        var sMensaje= intent.extras?.getString("usuario").orEmpty()+

                "\n"+intent.extras?.getString("contrasena").orEmpty()

        tvMensaje.setText(sMensaje)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)

            insets

        }

    }

}

