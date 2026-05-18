package com.example.labtask13

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class AddCourseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_course)

        val spinnerCredit = findViewById<Spinner>(R.id.spinnerCredit)
        val spinnerSemester = findViewById<Spinner>(R.id.spinnerSemester)

        spinnerCredit.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            arrayOf("1", "2", "3", "4")
        )

        spinnerSemester.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            arrayOf(
                "Spring 2025",
                "Summer 2025",
                "Fall 2025"
            )
        )

        val progressBar =
            findViewById<ProgressBar>(R.id.progressBar)

        findViewById<Button>(R.id.btnSave)
            .setOnClickListener {

                val courseName =
                    findViewById<EditText>(R.id.etCourseName)
                        .text.toString()

                val courseCode =
                    findViewById<EditText>(R.id.etCourseCode)
                        .text.toString()

                val instructor =
                    findViewById<EditText>(R.id.etInstructor)
                        .text.toString()

                if (
                    courseName.isEmpty() ||
                    courseCode.isEmpty() ||
                    instructor.isEmpty()
                ) {

                    Toast.makeText(
                        this,
                        "Required fields missing",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@setOnClickListener
                }

                progressBar.visibility = View.VISIBLE

                val ref =
                    FirebaseDatabase.getInstance()
                        .getReference("courses")

                val id = ref.push().key!!

                val course = Course(
                    id,
                    courseName,
                    courseCode,
                    instructor,
                    spinnerCredit.selectedItem.toString(),
                    findViewById<EditText>(R.id.etSchedule)
                        .text.toString(),
                    findViewById<EditText>(R.id.etRoom)
                        .text.toString(),
                    spinnerSemester.selectedItem.toString()
                )

                ref.child(id).setValue(course)
                    .addOnSuccessListener {

                        progressBar.visibility = View.GONE

                        Toast.makeText(
                            this,
                            "Course Added",
                            Toast.LENGTH_SHORT
                        ).show()

                        finish()
                    }
            }

        findViewById<Button>(R.id.btnCancel)
            .setOnClickListener {

                finish()
            }
    }
}