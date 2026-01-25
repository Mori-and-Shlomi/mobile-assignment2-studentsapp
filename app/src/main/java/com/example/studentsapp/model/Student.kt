package com.example.studentsapp.model

data class Student(
    val uid: Long,
    var name: String,
    var studentId: String,
    var phone: String,
    var address: String,
    var checked: Boolean = false,
    val photoRes: Int
)
