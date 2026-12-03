package com.example.studentrecords.util

fun validateStudent(name: String, course: String, yearText: String): String? {
    if (name.isBlank()) return "Name cannot be empty"
    if (course.isBlank()) return "Course cannot be empty"
    val year = yearText.toIntOrNull()
    if (year == null || year !in 1..5) return "Year must be a number between 1 and 5"
    return null
}
