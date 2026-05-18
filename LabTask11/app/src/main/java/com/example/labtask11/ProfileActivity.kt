package com.example.labtask11


import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        prefs = getSharedPreferences("ProfilePrefs", MODE_PRIVATE)

        val etStudentId = findViewById<EditText>(R.id.etStudentId)
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val spinnerDepartment = findViewById<Spinner>(R.id.spinnerDepartment)
        val spinnerYear = findViewById<Spinner>(R.id.spinnerYear)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)

        val departments =
            arrayOf("CSE", "EEE", "BBA", "English", "Law")

        val years =
            arrayOf("1st Year", "2nd Year", "3rd Year", "4th Year")

        spinnerDepartment.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            departments
        )

        spinnerYear.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            years
        )

        etStudentId.setText(prefs.getString("student_id", ""))
        etFullName.setText(prefs.getString("full_name", ""))
        etEmail.setText(prefs.getString("email", ""))

        val savedName = prefs.getString("full_name", "")

        tvWelcome.text = "Welcome back, $savedName!"

        findViewById<Button>(R.id.btnSaveProfile).setOnClickListener {

            prefs.edit()
                .putString("student_id", etStudentId.text.toString())
                .putString("full_name", etFullName.text.toString())
                .putString("email", etEmail.text.toString())
                .putString(
                    "department",
                    spinnerDepartment.selectedItem.toString()
                )
                .putString(
                    "year",
                    spinnerYear.selectedItem.toString()
                )
                .apply()

            Toast.makeText(
                this,
                "Profile Saved",
                Toast.LENGTH_SHORT
            ).show()

            tvWelcome.text =
                "Welcome back, ${etFullName.text}!"
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}