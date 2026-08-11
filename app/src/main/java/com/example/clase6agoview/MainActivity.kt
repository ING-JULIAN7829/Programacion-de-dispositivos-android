package com.example.clase6agoview



import android.os.Bundle

import android.view.View

import android.widget.ArrayAdapter

import android.widget.Button

import android.widget.EditText

import android.widget.ListView

import androidx.activity.enableEdgeToEdge

import androidx.appcompat.app.AppCompatActivity

import androidx.core.view.ViewCompat

import androidx.core.view.WindowInsetsCompat



class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var etCiudad: EditText

    lateinit var btAgregar: Button

    lateinit var lvCiudades: ListView



    lateinit var listCiudades: MutableList<String>



    lateinit var adapterCiudades: ArrayAdapter<String>



    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        etCiudad=findViewById<EditText>(R.id.editTextCiudad)

        btAgregar=findViewById<Button>(R.id.buttonAgregar)

        lvCiudades=findViewById<ListView>(R.id.listViewCiudades)



        btAgregar.setOnClickListener(this)



        listCiudades= ArrayList<String>()

        listCiudades.add("Bogota")

        listCiudades.add("Cali")

        listCiudades.add("Medayork")



        adapterCiudades= ArrayAdapter(this, android.R.layout.simple_list_item_1,listCiudades)

        adapterCiudades.setDropDownViewResource(android.R.layout.simple_expandable_list_item_1)

        lvCiudades.setAdapter(adapterCiudades)



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)

            insets

        }

    }



    override fun onClick(p0: View?) {

        listCiudades.add(etCiudad.text.toString())

        lvCiudades.setAdapter(adapterCiudades)

    }

}

