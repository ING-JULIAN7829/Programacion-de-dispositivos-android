package com.example.clase6agoview



import android.os.Bundle

import android.view.View
import android.widget.AdapterView

import android.widget.ArrayAdapter

import android.widget.Button

import android.widget.EditText

import android.widget.ListView
import android.widget.Toast

import androidx.activity.enableEdgeToEdge

import androidx.appcompat.app.AppCompatActivity

import androidx.core.view.ViewCompat

import androidx.core.view.WindowInsetsCompat

//Para el 3 ejercicio que es seleccionar un elemento para eliminar y pedir confirmacion

import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity(), View.OnClickListener , AdapterView.OnItemClickListener {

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


        //Seleccionamos los triggers de los eventos
        btAgregar.setOnClickListener(this)
        lvCiudades.setOnItemClickListener(this)

        listCiudades= ArrayList<String>()

        listCiudades.add("Bogota")

        listCiudades.add("Cali")

        listCiudades.add("Medayork")



        adapterCiudades= ArrayAdapter(this, android.R.layout.simple_list_item_1,listCiudades)

        adapterCiudades.setDropDownViewResource(android.R.layout.simple_expandable_list_item_1)

        lvCiudades.setAdapter(adapterCiudades)

        //Despues de agregar borramos el texto escrito por el usuario



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)

            insets

        }

    }



    override fun onClick(p0: View?) {

        //Nueva funcionalidad -> Evitar que el usuario agregue un campo vacio
        val ciudad = etCiudad.text.toString()

        if(ciudad.isBlank()) { //IsnotBlank valida que la funcion no este vacia y no contenga espacios
            Toast.makeText(this, "Error Campos vacios", Toast.LENGTH_SHORT).show()
        }
        //no permite registrar ciudades ya registradas
        for (city in listCiudades) {
            if(city.equals(ciudad , ignoreCase = true)) {
                Toast.makeText(this, "Ciudad ya registrada", Toast.LENGTH_SHORT).show()
                return
            }
        }

        listCiudades.add(etCiudad.text.toString())

        lvCiudades.setAdapter(adapterCiudades)
        //mejor ux cuando el usuario escriba y agregue la ciutad se borra el editText
        etCiudad.setText("")


    }

    override fun onItemClick(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
        val ciudadSeleccionada = listCiudades [p2]

        //creamos la respuesta de confirmacion
        AlertDialog.Builder(this)
            .setTitle("¿Deseas eliminar la ciudad?")
            .setMessage("La ciudad ${ciudadSeleccionada} va a ser eliminada ")
            .setPositiveButton("Si") {dialog , which ->
                listCiudades.remove(ciudadSeleccionada)
                adapterCiudades.notifyDataSetChanged()
            }
            .setNegativeButton("No") { dialog, which ->
                dialog.dismiss()
            }
            .show()

    }
}

