package com.example.authapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authapp.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)

        prefManager = PrefManager.getInstance(this)

        setContentView(binding.root)

        with(binding) {
            btnRegister.setOnClickListener {
                val username = edtUsername.text.toString()
                val password = edtPassword.text.toString()
                val confirmPassword = edtPasswordConfirm.text.toString()

                //handle kalau username atau password atau confirm itu kosong / belum diisi
                if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                    Toast.makeText(
                        this@RegisterActivity,
                        "semua field harus diisi.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                // handle jika password dan confirm password tidak sesuai
                else if (password != confirmPassword) {
                    Toast.makeText(
                        this@RegisterActivity,
                        "Pasword dan confirm password tidak sesuai.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                else {
                    // jika sudah sesuai semua persyaratan register
                    // simpan data ke sharedpreferences
                    prefManager.saveUsername(username)
                    prefManager.savePassword(password)
                    prefManager.setLoggedIn(true)
                }
            }
        }
    }
    // buat fungsi untuk navigasi setelah register berhasil

    fun checkLoginStatus() {
        var isLoggedIn = prefManager.isLoggedIn()
        if (isLoggedIn) {
            // jika sukses login
            // navigasi user ke halaman main
            Toast.makeText(
                this@RegisterActivity,
                "Register Berhasil",
                Toast.LENGTH_SHORT
            ).show()

            var intent = Intent(this@RegisterActivity, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
        else {
            // jika gagal register
            // munculkan toast gagal
            Toast.makeText(
                this@RegisterActivity,
                "Register gagal",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}