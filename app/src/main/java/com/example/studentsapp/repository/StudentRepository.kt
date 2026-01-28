package com.example.studentsapp.repository

import com.example.studentsapp.model.Student
import com.example.studentsapp.R
import java.util.concurrent.atomic.AtomicLong

object StudentRepository {
    private val counter = AtomicLong(1)
    private val list = mutableListOf<Student>()

    fun getAll(): List<Student> = list.toList()

    fun getByUid(uid: Long): Student? = list.find { it.uid == uid }

    fun add(name: String, studentId: String, phone: String, address: String): Student {
        val s = Student(
            uid = counter.getAndIncrement(),
            name = name,
            studentId = studentId,
            phone = phone,
            address = address,
            checked = false,
            photoRes = R.drawable.default_profile
        )
        list.add(0, s)

        return s
    }

    fun update(updated: Student) {
        val idx = list.indexOfFirst { it.uid == updated.uid }
        if (idx >= 0) list[idx] = updated
    }

    fun delete(uid: Long) {
        list.removeAll { it.uid == uid }
    }

    fun setChecked(uid: Long, checked: Boolean) {
        getByUid(uid)?.let { it.checked = checked }
    }
}
