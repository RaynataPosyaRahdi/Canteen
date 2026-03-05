package com.example.kuisharike4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.daftarmenu)

        val nama = intent.getStringExtra("nama")
        val nim = intent.getStringExtra("nim")

        val btnMacaroon = findViewById<Button>(R.id.btnMacaroon)
        val btnIceCream = findViewById<Button>(R.id.btnIceCream)
        val btnCupcake = findViewById<Button>(R.id.btnCupcake)
        val btnSate = findViewById<Button>(R.id.btnSate)
        val btnSoto = findViewById<Button>(R.id.btnSoto)

        btnMacaroon.setOnClickListener {
            bukaDetail(nama, nim, "Macaroon", 15000)
        }

        btnIceCream.setOnClickListener {
            bukaDetail(nama, nim, "Ice Cream", 15000)
        }

        btnCupcake.setOnClickListener {
            bukaDetail(nama, nim, "Cup Cake", 15000)
        }

        btnSate.setOnClickListener {
            bukaDetail(nama, nim, "Sate Ayam", 20000)
        }

        btnSoto.setOnClickListener {
            bukaDetail(nama, nim, "Soto Ayam", 14000)
        }
    }

    private fun bukaDetail(nama: String?, nim: String?, menu: String, harga: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("nama", nama)
        intent.putExtra("nim", nim)
        intent.putExtra("menu", menu)
        intent.putExtra("harga", harga)
        startActivity(intent)
    }
}