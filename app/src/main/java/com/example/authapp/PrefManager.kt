package com.example.authapp

import android.content.Context
import android.content.SharedPreferences


class PrefManager private constructor(context: Context){
    private val sharedPreferences: SharedPreferences

    companion object{
        private const val PREF_FILENAME = "AuthAppPref"
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
        private const val KEY_USERNAME = "username"
        private const val KEY_PASSWORD = "password"

        @Volatile
        private var instance: PrefManager? = null

        fun getInstance(context: Context): PrefManager{
            return instance ?: synchronized(this) {
                instance ?: PrefManager(context.applicationContext).also {
                    instance = it
                }
            }
        }
    }


    init {
        sharedPreferences= context.getSharedPreferences(PREF_FILENAME, Context.MODE_PRIVATE)
    }

    // fungsi untuk menyimpan flag apakah user sudah login atau belum
    // type boolean
    fun setLoggedIn(isLoggedIn: Boolean) {
        //buat editor
        val editor = sharedPreferences.edit()

        //assign new valuee KEY dan VALUE
        editor.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn)

        // apply perubahan
        editor.apply()
    }

    // fungsi untuk cek apakah user sudah login atau belum
    fun isLoggedIn(): Boolean {
        // return value yang disimpan di key KEY_IS_LOGGED_IN dengan default false
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    //fungsi untuk simpan username
    fun saveUsername(username: String){
        //buat editor
        val editor = sharedPreferences.edit()

        // data username
        editor.putString(KEY_USERNAME, username)

        //apply perubahan data
        editor.apply()
    }

    //fungsi untuk simpan password
    // ini hanya untuk studi kasus
    // di production tidak boleh simpan password di sharepreference
    fun savePassword(password: String) {
        //buat editor
        val editor = sharedPreferences.edit()

        // simpan data password dengan KEY dan VALUE
        editor.putString(KEY_PASSWORD, password)

        // apply perubahan data
        editor.apply()
    }

    fun getUsername(): String {
        // get username by KEY jika kosong kemblaikan empty string
        return sharedPreferences.getString(KEY_USERNAME, "") ?: ""
    }

    // fungsi untuk get password
    fun getPassword(): String {
        return sharedPreferences.getString(KEY_PASSWORD, "") ?: ""
    }

}