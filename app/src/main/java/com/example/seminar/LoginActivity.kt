package com.example.seminar

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.text.style.ClickableSpan
import android.view.View
import android.text.method.LinkMovementMethod
import android.graphics.Color

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login2)

        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnLogin = findViewById<MaterialButton>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)

        val savedEmail = sharedPref.getString("email", "") ?: ""
        val savedNoHp = sharedPref.getString("nohp", "") ?: ""
        val savedPass = sharedPref.getString("password", "") ?: ""

        // register text (clickable)
        val text = "Belum punya akun? Register"
        val spannable = SpannableString(text)

        val start = text.indexOf("Register")
        val end = start + "Register".length

        spannable.setSpan(
            ForegroundColorSpan(Color.parseColor("#1E90FF")),
            start,
            end,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        spannable.setSpan(object : ClickableSpan() {
            override fun onClick(widget: View) {
                startActivity(Intent(this@LoginActivity, RegisterActivity::class.java))
            }
        }, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        tvRegister.text = spannable
        tvRegister.movementMethod = LinkMovementMethod.getInstance()

        etEmail.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val input = s.toString()
                if (input.isEmpty()) {
                    etEmail.error = "Wajib diisi"
                } else {
                    etEmail.error = null
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        btnLogin.setOnClickListener {
            val input = etEmail.text.toString().trim().lowercase()
            val pass = etPassword.text.toString().trim()

            // AMBIL DATA TERBARU DARI SHAREDPREF DI SINI
            val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)
            val savedEmail = sharedPref.getString("email", "") ?: ""
            val savedNoHp = sharedPref.getString("nohp", "") ?: ""
            val savedPass = sharedPref.getString("password", "") ?: ""

            if (input.isEmpty()) {
                etEmail.error = "Wajib diisi"
                return@setOnClickListener
            }
            if (pass.isEmpty()) {
                etPassword.error = "Wajib diisi"
                return@setOnClickListener
            }

            // cek kecocokan
            val isMatchUser = (input == savedEmail || input == savedNoHp)
            val isMatchPass = (pass == savedPass)

            if (isMatchUser && isMatchPass) {
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            } else {
                if (!isMatchUser) {
                    Toast.makeText(this, "User tidak terdaftar!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Password salah!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}