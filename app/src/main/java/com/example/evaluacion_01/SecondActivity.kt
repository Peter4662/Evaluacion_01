package com.example.evaluacion_01

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {

    lateinit var btnBack: Button
    lateinit var btnWeb: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnBack = findViewById(R.id.btnBack)
        btnWeb = findViewById(R.id.btnWeb)
        val url = "https://www.cuvalles.udg.mx/"

        btnWeb.setOnClickListener {
            val intentWeb = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intentWeb)
        }

        btnBack.setOnClickListener {
            val intentBack = Intent(this, MainActivity::class.java)
            startActivity(intentBack)
        }

        val name = intent.getStringExtra("name")
        val addedName= findViewById<TextView>(R.id.txtwelcome)
        addedName.text = "Bienvenido $name"

    }
}