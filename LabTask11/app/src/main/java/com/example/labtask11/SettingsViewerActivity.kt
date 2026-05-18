package com.example.labtask11

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class SettingsViewerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings_viewer)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val tvSavedData = findViewById<TextView>(R.id.tvSavedData)

        val prefs: SharedPreferences =
            getSharedPreferences("AppSettings", MODE_PRIVATE)

        val name = prefs.getString("student_name", "")
        val theme = prefs.getString("theme", "")
        val notifications = prefs.getBoolean("notifications", false)
        val language = prefs.getString("language", "")
        val fontSize = prefs.getInt("font_size", 12)
        val lastSaved = prefs.getLong("last_saved", 0)

        if (name == "") {
            tvSavedData.text =
                "No settings saved. Go back and save your preferences."
        } else {

            val date = SimpleDateFormat(
                "dd/MM/yyyy hh:mm a",
                Locale.getDefault()
            ).format(Date(lastSaved))

            tvSavedData.text =
                """
                Name: $name
                
                Theme: $theme
                
                Notifications: $notifications
                
                Language: $language
                
                Font Size: $fontSize
                
                Last Saved: $date
                """.trimIndent()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}