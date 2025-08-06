package com.example.ryujin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var  dbHelper: UserDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = UserDatabaseHelper(this)

        val etusername = findViewById<EditText>(R.id.name)
        val etpassword = findViewById<EditText>(R.id.pas)
        val btnlogin = findViewById<Button>(R.id.lo)

        btnlogin.setOnClickListener {
            val username = etusername.text.toString()
            val password = etpassword.text.toString()

            if (username.isEmpty() || password.isEmpty()){
                Toast.makeText(this, "harap isi semua field", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val isiValid = dbHelper.checkUser(username,password)
            if (isiValid) {
                Toast.makeText(this, "login berhasil", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, home::class.java)

                intent.putExtra("username", username) //kirim data username
                startActivity(intent)
                //tutup mainactivity agar tidak bisa balik pakai tombol back
                finish()
            }else{
                Toast.makeText(this, "login gagal: user tidak ditemukan", Toast.LENGTH_SHORT).show()
            }
        }

        }
    }
