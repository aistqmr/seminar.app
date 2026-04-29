package com.example.seminar

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        // 1. Inisialisasi View
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnBack = findViewById<MaterialButton>(R.id.btnBack)

        // 2. Mengambil data dari Intent yang dikirim FormActivity
        val resNama = intent.getStringExtra("nama")
        val resEmail = intent.getStringExtra("email")
        val resHp = intent.getStringExtra("hp")
        val resGender = intent.getStringExtra("gender")
        val resSeminar = intent.getStringExtra("seminar")

        // 3. Menampilkan data ke TextView
        // Pastikan variabel yang digunakan adalah resNama, resEmail, dsb.
        tvResult.text = """
            Pendaftaran Berhasil!
            
            Nama: $resNama
            Email: $resEmail
            No HP: $resHp
            Gender: $resGender
            Seminar: $resSeminar
        """.trimIndent()

        // 4. Tombol Kembali ke Halaman Utama (HomeActivity)
        btnBack.setOnClickListener {
            val i = Intent(this, HomeActivity::class.java)
            // Flag ini berguna agar saat kembali, tumpukan activity sebelumnya dibersihkan
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(i)
            finish() // Menutup halaman hasil agar tidak bisa di-"back" manual
        }
    }
}