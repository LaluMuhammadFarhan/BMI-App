package com.example.bmiapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTinggi = findViewById<EditText>(R.id.etTinggi)
        val etBerat = findViewById<EditText>(R.id.etBerat)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        btnHitung.setOnClickListener {

            val tinggiStr = etTinggi.text.toString()
            val beratStr = etBerat.text.toString()

            if (tinggiStr.isEmpty() || beratStr.isEmpty()) {
                Toast.makeText(this, "Input tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val tinggi = tinggiStr.toDouble() / 100
            val berat = beratStr.toDouble()

            val bmi = berat / tinggi.pow(2)

            val kategori = when {
                bmi < 18.5 -> "Kurus"
                bmi < 24.9 -> "Normal"
                bmi < 29.9 -> "Gemuk"
                else -> "Obesitas"
            }

            tvHasil.text = "BMI: %.2f\nKategori: %s".format(bmi, kategori)
        }
    }
}