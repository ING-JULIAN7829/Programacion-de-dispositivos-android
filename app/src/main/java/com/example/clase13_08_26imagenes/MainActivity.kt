package com.example.clase13_08_26imagenes

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.security.Principal

class MainActivity : AppCompatActivity() , View.OnClickListener{

    lateinit var imagenGrande: ImageView
    lateinit var contenedorImagenes: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {



        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        imagenGrande = findViewById(R.id.imagenprincipal)
        contenedorImagenes = findViewById(R.id.container)


    }



    override fun onClick(p0: View?) {
        TODO("Not yet implemented")
    }
}