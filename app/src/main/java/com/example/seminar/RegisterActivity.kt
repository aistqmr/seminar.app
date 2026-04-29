package com.example.seminar

import android.text.TextWatcher
import android.text.Editable
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.util.Patterns
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_regist)

        // INPUT
        val etNama = findViewById<TextInputEditText>(R.id.etNama)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmailReg)
        val etNoHp = findViewById<TextInputEditText>(R.id.etNoHp)
        val etPass = findViewById<TextInputEditText>(R.id.etPassReg)
        val etConfirm = findViewById<TextInputEditText>(R.id.etConfirmPass)
        val btnRegister = findViewById<MaterialButton>(R.id.btnRegister)
        val tvLogin = findViewById<TextView>(R.id.tvLogin)

        // Validasi Email Real-time
        etEmail.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val email = s.toString()
                if (email.isNotEmpty() && !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    etEmail.error = "Format email salah (contoh: user@mail.com)"
                } else {
                    etEmail.error = null
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Validasi No HP Real-time
        etNoHp.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val hp = s.toString()
                if (hp.isNotEmpty()) {
                    if (!hp.startsWith("08")) {
                        etNoHp.error = "Harus diawali 08"
                    } else if (hp.length < 10 || hp.length > 13) {
                        etNoHp.error = "Panjang harus 10-13 digit"
                    } else {
                        etNoHp.error = null
                    }
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

            // Validasi Password Real-time
            etPass.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (s.toString().length < 6) {
                    etPass.error = "Minimal 6 karakter"
                } else {
                    etPass.error = null
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // SHARED PREF
        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)

        // CLICKABLE LOGIN TEXT
        val text = "Sudah punya akun? Login"
        val spannable = SpannableString(text)

        val start = text.indexOf("Login")
        val end = start + "Login".length

        spannable.setSpan(
            ForegroundColorSpan(Color.parseColor("#072D8E")),
            start,
            end,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        spannable.setSpan(object : ClickableSpan() {
            override fun onClick(widget: View) {
                finish()
            }
        }, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        tvLogin.text = spannable
        tvLogin.movementMethod = LinkMovementMethod.getInstance()

        // REGISTER BUTTON
        btnRegister.setOnClickListener {

            val nama = etNama.text.toString().trim()
            val email = etEmail.text.toString().trim().lowercase()
            val noHp = etNoHp.text.toString().trim()
            val pass = etPass.text.toString().trim()
            val confirm = etConfirm.text.toString().trim()

            // VALIDASI
            if (nama.isEmpty()) {
                etNama.error = "Wajib diisi"
                return@setOnClickListener
            }

            if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.error = "Email tidak valid"
                return@setOnClickListener
            }

            if (noHp.isEmpty() || !Patterns.PHONE.matcher(noHp).matches()) {
                etNoHp.error = "No HP tidak valid"
                return@setOnClickListener
            }

            if (pass.isEmpty() || pass.length < 6) {
                etPass.error = "Minimal 6 karakter"
                return@setOnClickListener
            }

            if (confirm.isEmpty()) {
                etConfirm.error = "Wajib diisi"
                return@setOnClickListener
            }

            if (pass != confirm) {
                etConfirm.error = "Password tidak sama"
                return@setOnClickListener
            }

            // SIMPAN DATA
            val editor = sharedPref.edit()
            editor.putString("nama", nama)
            editor.putString("email", email)
            editor.putString("nohp", noHp)
            editor.putString("password", pass)
            editor.apply()

            Toast.makeText(this, "Register berhasil!", Toast.LENGTH_SHORT).show()

            finish()
        }
    }
}