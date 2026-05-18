package com.example.labtask12

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity() {

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        auth = FirebaseAuth.getInstance()

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirmPassword = etConfirmPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Snackbar.make(btnRegister, "All fields required", Snackbar.LENGTH_LONG).show()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Snackbar.make(btnRegister, "Invalid email", Snackbar.LENGTH_LONG).show()
                return@setOnClickListener
            }

            if (password.length < 8) {
                Snackbar.make(btnRegister, "Password must be 8 characters", Snackbar.LENGTH_LONG).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Snackbar.make(btnRegister, "Passwords do not match", Snackbar.LENGTH_LONG).show()
                return@setOnClickListener
            }

            progressBar.visibility = View.VISIBLE

            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener {

                    progressBar.visibility = View.GONE

                    if (it.isSuccessful) {

                        startActivity(
                            Intent(this, HomeActivity::class.java)
                        )

                        finish()

                    } else {

                        Snackbar.make(
                            btnRegister,
                            it.exception?.message ?: "Error",
                            Snackbar.LENGTH_LONG
                        ).show()
                    }
                }
        }

        findViewById<TextView>(R.id.tvLogin).setOnClickListener {

            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}