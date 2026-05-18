package com.example.labtask13

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.FirebaseDatabase

class CourseAdapter(
    val context: Context,
    var list: MutableList<Course>
) : RecyclerView.Adapter<CourseAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_course, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val course = list[position]

        holder.itemView.findViewById<TextView>(R.id.tvCourseName)
            .text = course.courseName

        holder.itemView.findViewById<TextView>(R.id.tvCourseCode)
            .text = "Code: ${course.courseCode}"

        holder.itemView.findViewById<TextView>(R.id.tvInstructor)
            .text = "Instructor: ${course.instructor}"

        holder.itemView.findViewById<TextView>(R.id.tvCredit)
            .text = "Credits: ${course.creditHours}"

        holder.itemView.findViewById<TextView>(R.id.tvSchedule)
            .text = "Schedule: ${course.schedule}"

        holder.itemView.findViewById<ImageButton>(R.id.btnEdit)
            .setOnClickListener {

                val intent =
                    Intent(context, EditCourseActivity::class.java)

                intent.putExtra("course", course)

                context.startActivity(intent)
            }

        holder.itemView.findViewById<ImageButton>(R.id.btnDelete)
            .setOnClickListener {

                AlertDialog.Builder(context)
                    .setTitle("Delete")
                    .setMessage("Delete this course?")
                    .setPositiveButton("Yes") { _, _ ->

                        FirebaseDatabase.getInstance()
                            .getReference("courses")
                            .child(course.id)
                            .removeValue()
                    }
                    .setNegativeButton("No", null)
                    .show()
            }

        holder.itemView.setOnClickListener {

            val intent =
                Intent(context, CourseDetailActivity::class.java)

            intent.putExtra("course", course)

            context.startActivity(intent)
        }
    }
}