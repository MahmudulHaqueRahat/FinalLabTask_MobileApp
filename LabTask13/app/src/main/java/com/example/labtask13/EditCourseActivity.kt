package com.example.labtask13

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class EditCourseActivity : AppCompatActivity() {

    lateinit var course: Course

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_course)

        course =
            intent.getSerializableExtra("course")
                    as Course

        val etCourseName =
            findViewById<EditText>(R.id.etCourseName)

        val etCourseCode =
            findViewById<EditText>(R.id.etCourseCode)

        val etInstructor =
            findViewById<EditText>(R.id.etInstructor)

        etCourseName.setText(course.courseName)
        etCourseCode.setText(course.courseCode)
        etInstructor.setText(course.instructor)

        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.text = "Update Course"

        btnSave.setOnClickListener {

            course.courseName = etCourseName.text.toString()
            course.courseCode = etCourseCode.text.toString()
            course.instructor = etInstructor.text.toString()

            FirebaseDatabase.getInstance()
                .getReference("courses")
                .child(course.id)
                .setValue(course)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Updated Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
        }

        findViewById<Button>(R.id.btnCancel)
            .text = "Delete"

        findViewById<Button>(R.id.btnCancel)
            .setOnClickListener {

                AlertDialog.Builder(this)
                    .setTitle("Delete")
                    .setMessage("Delete this course?")
                    .setPositiveButton("Yes") { _, _ ->

                        FirebaseDatabase.getInstance()
                            .getReference("courses")
                            .child(course.id)
                            .removeValue()

                        finish()
                    }
                    .setNegativeButton("No", null)
                    .show()
            }
    }
}