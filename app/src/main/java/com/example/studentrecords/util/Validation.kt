package com.example.studentrecords.util

fun validateStudent(name: String, course: String, yearText: String): String? {
    if (name.isBlank()) return "Name cannot be empty"
    if (course.isBlank()) return "Course cannot be empty"
    val year = yearText.toIntOrNull()
    if (year == null || year !in 1..5) return "Year must be a number between 1 and 5"
    return null
}
fun validateStudent(
    name: String,
    course: String,
    yearText: String
): String? {

    if (name.isBlank()) {
        return "Student name is required."
    }

    if (course.isBlank()) {
        return "Course is required."
    }

    val yearLevel = yearText.toIntOrNull()

    if (yearLevel == null || yearLevel !in 1..5) {
        return "Year level must be a number from 1 to 5."
    }

    return null
}
