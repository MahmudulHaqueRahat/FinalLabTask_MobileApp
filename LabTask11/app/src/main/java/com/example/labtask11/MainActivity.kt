package com.example.labtask11

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat

class MainActivity : AppCompatActivity() {

    lateinit var prefs: SharedPreferences

    lateinit var etStudentName: EditText
    lateinit var radioGroupTheme: RadioGroup
    lateinit var rbLight: RadioButton
    lateinit var rbDark: RadioButton
    lateinit var rbSystem: RadioButton
    lateinit var switchNotifications: SwitchCompat
    lateinit var spinnerLanguage: Spinner
    lateinit var seekBarFont: SeekBar
    lateinit var tvFontSize: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences("AppSettings", MODE_PRIVATE)

        etStudentName = findViewById(R.id.etStudentName)
        radioGroupTheme = findViewById(R.id.radioGroupTheme)
        rbLight = findViewById(R.id.rbLight)
        rbDark = findViewById(R.id.rbDark)
        rbSystem = findViewById(R.id.rbSystem)
        switchNotifications = findViewById(R.id.switchNotifications)
        spinnerLanguage = findViewById(R.id.spinnerLanguage)
        seekBarFont = findViewById(R.id.seekBarFont)
        tvFontSize = findViewById(R.id.tvFontSize)

        val languages = arrayOf("English", "Bangla", "Arabic", "French")
        spinnerLanguage.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            languages
        )

        seekBarFont.progress = 0

        seekBarFont.setOnSeekBarChangeListener(object :
            SeekBar.OnSeekBarChangeListener {

            override fun onProgressChanged(
                seekBar: SeekBar?,
                progress: Int,
                fromUser: Boolean
            ) {
                val size = progress + 12
                tvFontSize.text = "Font Size: $size"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            saveSettings()
        }

        findViewById<Button>(R.id.btnReset).setOnClickListener {
            resetSettings()
        }

        findViewById<Button>(R.id.btnView).setOnClickListener {
            startActivity(Intent(this, SettingsViewerActivity::class.java))
        }

        findViewById<Button>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        loadSettings()
    }

    override fun onResume() {
        super.onResume()
        loadSettings()
    }

    private fun saveSettings() {

        val theme = when (radioGroupTheme.checkedRadioButtonId) {
            R.id.rbLight -> "Light"
            R.id.rbDark -> "Dark"
            else -> "System Default"
        }

        val editor = prefs.edit()

        editor.putString("student_name", etStudentName.text.toString())
        editor.putString("theme", theme)
        editor.putBoolean("notifications", switchNotifications.isChecked)
        editor.putString("language", spinnerLanguage.selectedItem.toString())
        editor.putInt("font_size", seekBarFont.progress + 12)
        editor.putLong("last_saved", System.currentTimeMillis())

        editor.apply()

        Toast.makeText(this, "Settings Saved", Toast.LENGTH_SHORT).show()
    }

    private fun loadSettings() {

        etStudentName.setText(
            prefs.getString("student_name", "")
        )

        when (prefs.getString("theme", "System Default")) {
            "Light" -> rbLight.isChecked = true
            "Dark" -> rbDark.isChecked = true
            else -> rbSystem.isChecked = true
        }

        switchNotifications.isChecked =
            prefs.getBoolean("notifications", false)

        val language =
            prefs.getString("language", "English")

        val position = (spinnerLanguage.adapter as ArrayAdapter<String>)
            .getPosition(language)

        spinnerLanguage.setSelection(position)

        val fontSize = prefs.getInt("font_size", 12)

        seekBarFont.progress = fontSize - 12

        tvFontSize.text = "Font Size: $fontSize"
    }

    private fun resetSettings() {

        prefs.edit().clear().apply()

        etStudentName.setText("")
        rbSystem.isChecked = true
        switchNotifications.isChecked = false
        spinnerLanguage.setSelection(0)
        seekBarFont.progress = 0
        tvFontSize.text = "Font Size: 12"

        Toast.makeText(this, "Reset Complete", Toast.LENGTH_SHORT).show()
    }
}