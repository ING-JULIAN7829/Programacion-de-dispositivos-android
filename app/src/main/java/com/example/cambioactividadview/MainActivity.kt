package com.example.cambioactividadview



import android.content.Intent

import android.os.Bundle

import android.view.View

import android.widget.Button

import android.widget.EditText

import androidx.activity.enableEdgeToEdge

import androidx.appcompat.app.AppCompatActivity

import androidx.core.view.ViewCompat

import androidx.core.view.WindowInsetsCompat



class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var etUsuario: EditText

    lateinit var etContra: EditText

    lateinit var btEnviar: Button



    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        etUsuario=findViewById<EditText>(R.id.editTextUsuario)

        etContra=findViewById<EditText>(R.id.editTextContra)

        btEnviar=findViewById<Button>(R.id.buttonEnviar)

        btEnviar.setOnClickListener(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)

            insets

        }

    }



    override fun onClick(p0: View?) {

        val i= Intent(this, SegundaActividad::class.java)

        i.putExtra("usuario",etUsuario.getText().toString());

        i.putExtra("contrasena",etContra.getText().toString());

        startActivity(i)

    }

}