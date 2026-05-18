package com.example.labtask12

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import java.text.SimpleDateFormat
import java.util.*

class HomeActivity : AppCompatActivity() {

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)

        auth = FirebaseAuth.getInstance()

        val user = auth.currentUser

        val tvInfo = findViewById<TextView>(R.id.tvInfo)

        val creationDate = SimpleDateFormat(
            "dd/MM/yyyy",
            Locale.getDefault()
        ).format(Date(user?.metadata?.creationTimestamp ?: 0))

        tvInfo.text =
            """
            You are logged in
            
            Email: ${user?.email}
            
            UID: ${user?.uid?.take(8)}
            
            Account Created: $creationDate
            """.trimIndent()

        findViewById<Button>(R.id.btnLogout).setOnClickListener {

            auth.signOut()

            val intent = Intent(this, LoginActivity::class.java)

            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
        }

        findViewById<Button>(R.id.btnUpdatePassword)
            .setOnClickListener {

                val newPassword =
                    findViewById<EditText>(R.id.etNewPassword)
                        .text.toString()

                val confirmPassword =
                    findViewById<EditText>(R.id.etConfirmPassword)
                        .text.toString()

                if (newPassword != confirmPassword) {

                    Toast.makeText(
                        this,
                        "Passwords do not match",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@setOnClickListener
                }

                user?.updatePassword(newPassword)
                    ?.addOnCompleteListener {

                        if (it.isSuccessful) {

                            Toast.makeText(
                                this,
                                "Password Updated",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
            }

        findViewById<Button>(R.id.btnDelete).setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Delete Account")
                .setMessage(
                    "Are you sure you want to delete account?"
                )
                .setPositiveButton("Yes") { _, _ ->

                    user?.delete()
                        ?.addOnCompleteListener {

                            Toast.makeText(
                                this,
                                "Account Deleted",
                                Toast.LENGTH_SHORT
                            ).show()

                            startActivity(
                                Intent(
                                    this,
                                    LoginActivity::class.java
                                )
                            )

                            finish()
                        }
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}