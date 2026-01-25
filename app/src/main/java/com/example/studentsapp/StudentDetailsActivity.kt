package com.example.studentsapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.example.studentsapp.repository.StudentRepository

class StudentDetailsActivity : AppCompatActivity() {
    companion object { const val EXTRA_UID = "extra_uid" }

    private var uid: Long = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_details)
        uid = intent.getLongExtra(EXTRA_UID, -1)
        refresh()

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        findViewById<Button>(R.id.edit_button).setOnClickListener {
            val i = Intent(this, EditStudentActivity::class.java)
            i.putExtra(EditStudentActivity.EXTRA_UID, uid)
            startActivity(i)
        }

        findViewById<Button>(R.id.delete_button).setOnClickListener {
            StudentRepository.delete(uid)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        refresh()
    }

    private fun refresh() {
        val s = StudentRepository.getByUid(uid)
        if (s == null) {
            finish()
            return
        }
        try {
            findViewById<ImageView>(R.id.profile_image_view).setImageResource(s.photoRes)
            findViewById<TextView>(R.id.name_text_view).text = "Name: ${s.name}"
            findViewById<TextView>(R.id.student_id_text_view).text = "ID: ${s.studentId}"
            findViewById<TextView>(R.id.phone_text_view).text = "Phone: ${s.phone}"
            findViewById<TextView>(R.id.address_text_view).text = "Address: ${s.address}"
            findViewById<CheckBox>(R.id.checked_checkbox).isChecked = s.checked
            findViewById<TextView>(R.id.checked_checkbox).text = if (s.checked) "Checked" else "Not checked"
        } catch (e: Exception) {
            e.printStackTrace()
            finish()
        }
    }
}
