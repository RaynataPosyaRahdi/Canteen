package com.example.kuisharike4

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val spinnerKelas = findViewById<Spinner>(R.id.spinnerKelas)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)

        val kelasList = arrayOf(
            "1st Year Student (2025/2026)",
            "2nd Year Student (2024/2025)",
            "3rd Year Student (2023/2024)",
            "4th Year Student (2022/2023)"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            kelasList
        )

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerKelas.adapter = adapter

        btnMasuk.setOnClickListener {

            val nama = etNama.text.toString()
            val nim = etNim.text.toString()
            val kelas = spinnerKelas.selectedItem.toString()

            if (nama.isEmpty() || nim.isEmpty()) {
                Toast.makeText(this, "Data tidak boleh kosong!", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, MenuActivity::class.java)
                intent.putExtra("nama", nama)
                intent.putExtra("nim", nim)
                intent.putExtra("kelas", kelas)
                startActivity(intent)
            }
        }
    }
}