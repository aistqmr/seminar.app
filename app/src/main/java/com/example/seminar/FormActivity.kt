package com.example.seminar

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class FormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val etNama = findViewById<TextInputEditText>(R.id.etNama)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etHp = findViewById<TextInputEditText>(R.id.etHp)
        val rg = findViewById<RadioGroup>(R.id.rgGender)
        val spinner = findViewById<Spinner>(R.id.spSeminar)
        val cb = findViewById<CheckBox>(R.id.cbSetuju)
        val btn = findViewById<MaterialButton>(R.id.btnSubmit)

        val list = arrayOf(
            "--- Pilih Seminar ---",
            "UI/UX Design",
            "Android Developer",
            "Data Science",
            "Cyber Security",
            "Cloud Computing"
        )

        if (spinner.selectedItemPosition == 0) {
            Toast.makeText(this, "Silakan pilih seminar terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        etEmail.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (!s.toString().contains("@")) {
                    etEmail.error = "Email harus mengandung @"
                } else {
                    etEmail.error = null
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        etHp.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val input = s.toString()
                if (!input.startsWith("08")) {
                    etHp.error = "Harus diawali 08"
                } else if (input.length < 10 || input.length > 13) {
                    etHp.error = "Panjang harus 10-13 digit"
                } else {
                    etHp.error = null
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, list)

        btn.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val hp = etHp.text.toString().trim()

            val selectedId = rg.checkedRadioButtonId
            val gender = if (selectedId != -1) {
                findViewById<RadioButton>(selectedId).text.toString()
            } else ""

            val seminar = spinner.selectedItem.toString()

            if (nama.isEmpty() || email.isEmpty() || hp.isEmpty() || gender.isEmpty()) {
                Toast.makeText(this, "Semua field wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (etEmail.error != null || etHp.error != null) {
                Toast.makeText(this, "Perbaiki kesalahan input dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!cb.isChecked) {
                Toast.makeText(this, "Centang persetujuan dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle("Konfirmasi")
                .setMessage("Apakah data yang Anda isi sudah benar?")
                .setPositiveButton("Ya") { _, _ ->
                    // Mengirim semua data ke ResultActivity (Kriteria Poin 5)
                    val i = Intent(this, ResultActivity::class.java).apply {
                        putExtra("nama", nama)
                        putExtra("email", email)
                        putExtra("hp", hp)
                        putExtra("gender", gender)
                        putExtra("seminar", seminar)
                    }
                    startActivity(i)
                }
                .setNegativeButton("Tidak", null)
                .show()
        }
    }
}