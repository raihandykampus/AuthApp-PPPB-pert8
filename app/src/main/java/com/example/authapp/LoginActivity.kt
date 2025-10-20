package com.example.authapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var prefManager: PrefManager
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        binding = ActivityLoginBinding.inflate(layoutInflater)
        prefManager = PrefManager.getInstance(this)


        setContentView(binding.root)

        with(binding) {

            txtRegister.setOnClickListener {
                var intent = Intent(
                    this@LoginActivity,
                    RegisterActivity::class.java
                )

                startActivity(intent)
            }

            // handle login
            btnLogin.setOnClickListener {
                // ambil username password
                val username = edtUsername.text.toString()
                val password = edtPassword.text.toString()


                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(
                        this@LoginActivity,
                        "Semua field harus diisi.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                else {
                    if (isValidCredential()) {
                        prefManager.setLoggedIn(true)

                        Toast.makeText(
                            this@LoginActivity,
                            "Login berhasil",
                            Toast.LENGTH_SHORT
                        ).show()

                        var intent = Intent(this@LoginActivity, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                }
            }
        }


    }
        // fungsi untuk memvalidasi username dan password
        fun isValidCredential(): Boolean {
            val username = prefManager.getUsername()
            val password = prefManager.getPassword()

            val inputUsername = binding.edtUsername.text.toString()
            val inputPassword = binding.edtPassword.text.toString()

            return username == inputUsername && password == inputPassword
        }
}