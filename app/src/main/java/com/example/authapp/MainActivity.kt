package com.example.authapp

import android.content.Intent
import android.os.Bundle
import android.preference.PreferenceManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()



        binding = ActivityMainBinding.inflate(layoutInflater)

        prefManager = PrefManager.getInstance(this)

        //sebelum render UI, cek dulu apakah sudah login
        checkLoginStatus()

        setContentView(binding.root)

        with(binding){
            val loggedInUsername = prefManager.getUsername()
            txtUsername.text = "Login sebagai: ${loggedInUsername}"

            // handle logout
            btnLogout.setOnClickListener {
                //set login = false
                prefManager.setLoggedIn(false)

                //navigasi ke login
                var intent = Intent(
                    this@MainActivity,
                    LoginActivity::class.java)
                startActivity(intent)
                finish()
            }
        }

    }

    // buat fungsi untuk cek status login
    fun checkLoginStatus() {
        // cek di pref manager apakah sudah login?
        val isLoggedIn = prefManager.isLoggedIn()

        // kalau belum navigation ke login activity
        if (!isLoggedIn) {
            // intent to login activity
            var intent = Intent(this@MainActivity, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}