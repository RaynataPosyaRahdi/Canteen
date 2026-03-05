package com.example.kuisharike4

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detailpesanan)

        val nama = intent.getStringExtra("nama")
        val nim = intent.getStringExtra("nim")
        val menu = intent.getStringExtra("menu")
        val harga = intent.getIntExtra("harga", 0)

        val tvInfo = findViewById<TextView>(R.id.tvInfo)
        val etJumlah = findViewById<EditText>(R.id.etJumlah)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)

        tvInfo.text = """
            Nama : $nama
            NIM  : $nim
            Menu : $menu
            Harga: Rp $harga
        """.trimIndent()

        btnHitung.setOnClickListener {

            val jumlah = etJumlah.text.toString().toIntOrNull() ?: 0
            val total = harga * jumlah

            tvTotal.text = "Total Bayar: Rp $total"
        }
    }
}