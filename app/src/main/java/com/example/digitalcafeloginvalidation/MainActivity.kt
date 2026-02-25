package com.example.digitalcafeloginvalidation

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEmail = findViewById<EditText>(R.id.etCollegeEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnValidate = findViewById<Button>(R.id.btnValidate)

        val collegeDomain = "@rajalakshmi.edu.in"

        btnValidate.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Both fields cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val emailRegex = Regex("^[A-Za-z0-9._%+-]+${Regex.escape(collegeDomain)}$")
            if (!emailRegex.matches(email)) {
                etEmail.error = "Enter valid college email ending with $collegeDomain"
                Toast.makeText(this, "Invalid college email id", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val passRegex = Regex("^(?=.*[A-Z])(?=.*[0-9])(?=.*[^A-Za-z0-9]).{12,}$")

            if (!passRegex.matches(password)) {
                etPassword.error = "Min 12 chars, 1 uppercase, 1 digit, 1 special symbol"
                Toast.makeText(this, "Invalid password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful!", Toast.LENGTH_SHORT).show()
        }
    }
}