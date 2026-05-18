package com.example.labtask13

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.database.*

class MainActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var adapter: CourseAdapter

    val list = mutableListOf<Course>()
    val filteredList = mutableListOf<Course>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        adapter = CourseAdapter(this, filteredList)

        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = adapter

        val emptyView = findViewById<LinearLayout>(R.id.emptyView)

        FirebaseDatabase.getInstance()
            .getReference("courses")
            .addValueEventListener(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    list.clear()

                    for (data in snapshot.children) {

                        val course =
                            data.getValue(Course::class.java)

                        if (course != null) {
                            list.add(course)
                        }
                    }

                    filteredList.clear()
                    filteredList.addAll(list)

                    adapter.notifyDataSetChanged()

                    emptyView.visibility =
                        if (list.isEmpty())
                            LinearLayout.VISIBLE
                        else
                            LinearLayout.GONE
                }

                override fun onCancelled(error: DatabaseError) {

                }
            })

        findViewById<FloatingActionButton>(R.id.fabAdd)
            .setOnClickListener {

                startActivity(
                    Intent(this, AddCourseActivity::class.java)
                )
            }

        findViewById<SearchView>(R.id.searchView)
            .setOnQueryTextListener(object :
                SearchView.OnQueryTextListener {

                override fun onQueryTextSubmit(query: String?) = false

                override fun onQueryTextChange(newText: String?): Boolean {

                    filteredList.clear()

                    for (course in list) {

                        if (
                            course.courseName.contains(
                                newText ?: "",
                                true
                            ) ||
                            course.courseCode.contains(
                                newText ?: "",
                                true
                            )
                        ) {
                            filteredList.add(course)
                        }
                    }

                    adapter.notifyDataSetChanged()

                    return true
                }
            })
    }
}