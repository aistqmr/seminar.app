package com.example.seminar

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class HomeActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // 1. Inisialisasi View
        val tvTitle = findViewById<TextView>(R.id.tvTitleApp)
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val tvUser = findViewById<TextView>(R.id.tvUserData)
        val btn = findViewById<MaterialButton>(R.id.btnDaftar)

        // 2. Ambil Data dari SharedPref (Cukup sekali panggil)
        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)
        val nama = sharedPref.getString("nama", "User")
        val email = sharedPref.getString("email", "-")
        val nohp = sharedPref.getString("nohp", "-")

        // 3. Set Teks sesuai permintaan
        tvTitle.text = "Halaman Utama"
        tvWelcome.text = "Selamat Datang, $nama"

        tvUser.text = """
            Nama: $nama
            Email: $email
            No HP: $nohp
        """.trimIndent()

        // 4. Navigasi ke Form Pendaftaran
        btn.setOnClickListener {
            startActivity(Intent(this, FormActivity::class.java))
        }
    }
}