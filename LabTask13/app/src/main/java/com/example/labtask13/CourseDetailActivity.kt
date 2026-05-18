package com.example.labtask13

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CourseDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_course_detail)

        val course =
            intent.getSerializableExtra("course")
                    as Course

        findViewById<TextView>(R.id.tvDetail).text =
            """
            Course Name: ${course.courseName}
            
            Course Code: ${course.courseCode}
            
            Instructor: ${course.instructor}
            
            Credit Hours: ${course.creditHours}
            
            Schedule: ${course.schedule}
            
            Room: ${course.room}
            
            Semester: ${course.semester}
            """.trimIndent()
    }
}