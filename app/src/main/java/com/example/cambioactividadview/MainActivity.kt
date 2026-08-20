package com.example.cambioactividadview

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), View.OnClickListener {
    lateinit var etUsuario: EditText
    lateinit var etContra: EditText
    lateinit var btEnviar: Button
    lateinit var confirmacion: TextView

    // Launcher registrado como propiedad de la clase
    private val lanzador = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val texto = result.data?.getStringExtra("Logueado").orEmpty()
            confirmacion.text = texto
        }
    }

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        etUsuario = findViewById(R.id.editTextUsuario)
        etContra = findViewById(R.id.editTextContra)
        btEnviar = findViewById(R.id.buttonEnviar)
        confirmacion = findViewById(R.id.tvConfirmacion)

        btEnviar.setOnClickListener(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onClick(p0: View?) {
        val i = Intent(this, SegundoActividad::class.java)
        i.putExtra("usuario", etUsuario.text.toString())
        i.putExtra("contrasena", etContra.text.toString())
        lanzador.launch(i)
    }
}