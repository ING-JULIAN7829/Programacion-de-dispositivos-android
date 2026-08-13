package com.example.clase11_08_2026

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() , View.OnClickListener{

    //variables
    lateinit var etPais: EditText
    lateinit var btAdicionar: Button
    lateinit var spPaises: Spinner
    lateinit var adaptePaises: ArrayAdapter<String>
    lateinit var listPaises: MutableList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Selectores
        etPais = findViewById<EditText>(R.id.editPais)
        btAdicionar = findViewById<Button>(R.id.botonAdicionar)
        spPaises= findViewById<Spinner>(R.id.spinnerPaises)

        listPaises= ArrayList<String>()
        listPaises.add("Venecos")
        listPaises.add("Palomos")

        adaptePaises= ArrayAdapter(this , android.R.layout.simple_list_item_1 , listPaises )
        adaptePaises.setDropDownViewResource(android.R.layout.simple_list_item_1)
        spPaises.setAdapter(adaptePaises)

        btAdicionar.setOnClickListener(this)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onClick(v: View?) {
        //Registrar ciudad
        var paisEscrito = etPais.text.toString()

        //Que el campo no este vacio
        if(paisEscrito.isBlank()) {
            Toast.makeText(this ,  "Error campos vacios" ,  Toast.LENGTH_SHORT) .show()
        }


        //Que no se repita una ciudad
        for (city in listPaises) {
            if(city.equals(paisEscrito , ignoreCase = true)) {
                Toast.makeText(this , "Ciuadad ya registrada" , Toast.LENGTH_SHORT).show()
                return;
            }
        }

        etPais.setText("")
        listPaises.add(paisEscrito)
        adaptePaises.notifyDataSetChanged()



    }
}