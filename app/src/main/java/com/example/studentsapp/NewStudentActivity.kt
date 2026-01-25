package com.example.studentsapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.studentsapp.repository.StudentRepository
import com.google.android.material.appbar.MaterialToolbar

class NewStudentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_student)

        val cancelButton = findViewById<Button>(R.id.cancel_button)
        cancelButton.setOnClickListener { finish() }

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }


        val nameEditText = findViewById<EditText>(R.id.name_edit_text)
        val studentIdEditText = findViewById<EditText>(R.id.student_id_edit_text)
        val phoneEditText = findViewById<EditText>(R.id.phone_edit_text)
        val addressEditText = findViewById<EditText>(R.id.address_edit_text)

        findViewById<Button>(R.id.save_button).setOnClickListener {
            val name = nameEditText.text.toString().trim()
            val studentId = studentIdEditText.text.toString().trim()
            val phone = phoneEditText.text.toString().trim()
            val address = addressEditText.text.toString().trim()

            if (name.isNotEmpty() && studentId.isNotEmpty() && phone.isNotEmpty() && address.isNotEmpty()) {
                StudentRepository.add(name, studentId, phone, address)
                finish()
            } else {
                // simple validation could show Toast (omitted for brevity)
            }
        }
    }
}

