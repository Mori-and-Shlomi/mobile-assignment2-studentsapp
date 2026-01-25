package com.example.studentsapp

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.studentsapp.repository.StudentRepository
import com.google.android.material.appbar.MaterialToolbar

class EditStudentActivity : AppCompatActivity() {
    companion object { const val EXTRA_UID = "extra_uid" }
    private var uid: Long = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_student)
        uid = intent.getLongExtra(EXTRA_UID, -1)
        val s = StudentRepository.getByUid(uid) ?: run { finish(); return }

        val editStudentToolbar = findViewById<MaterialToolbar>(R.id.edit_student_toolbar)
        editStudentToolbar.setNavigationOnClickListener { finish() }

        val cancelButton = findViewById<Button>(R.id.cancel_button)
        cancelButton.setOnClickListener { finish() }

        val nameEditText = findViewById<EditText>(R.id.name_edit_text)
        val studentIdEditText = findViewById<EditText>(R.id.student_id_edit_text)
        val phoneEditText = findViewById<EditText>(R.id.phone_edit_text)
        val addressEditText = findViewById<EditText>(R.id.address_edit_text)
        val isCheckedCheckBox = findViewById<CheckBox>(R.id.checked_checkbox)

        nameEditText.setText(s.name)
        studentIdEditText.setText(s.studentId)
        phoneEditText.setText(s.phone)
        addressEditText.setText(s.address)
        isCheckedCheckBox.isChecked = s.checked

        findViewById<Button>(R.id.save_button).setOnClickListener {
            val name = nameEditText.text.toString().trim()
            val studentId = studentIdEditText.text.toString().trim()
            val phone = phoneEditText.text.toString().trim()
            val address = addressEditText.text.toString().trim()
            val isChecked = isCheckedCheckBox.isChecked
            if (name.isNotEmpty() && studentId.isNotEmpty() && phone.isNotEmpty() && address.isNotEmpty()) {
                s.name = name
                s.studentId = studentId
                s.phone = phone
                s.address = address
                s.checked = isChecked
                StudentRepository.update(s)
                finish()
            }
        }
    }
}
