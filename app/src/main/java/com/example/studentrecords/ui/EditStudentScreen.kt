package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.util.validateStudent

@Composable
fun EditStudentScreen(
    viewModel: StudentViewModel,
    studentId: Int,
    onDone: () -> Unit
) {
    var loadedStudent by remember { mutableStateOf<Student?>(null) }
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var yearText by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(studentId) {
        val student = viewModel.getStudent(studentId)
        if (student != null) {
            loadedStudent = student
            name = student.name
            course = student.course
            yearText = student.yearLevel.toString()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Edit Student",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Student Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = course,
            onValueChange = { course = it },
            label = { Text("Course") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = yearText,
            onValueChange = { yearText = it },
            label = { Text("Year Level") },
            modifier = Modifier.fillMaxWidth()
        )

        if (errorMessage != null) {
            Text(
                text = errorMessage!!,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = {
                    val error = validateStudent(name, course, yearText)
                    if (error != null) {
                        errorMessage = error
                    } else {
                        errorMessage = null
                        val parsedYear = yearText.toIntOrNull() ?: 1
                        val updated = loadedStudent?.copy(
                            name = name,
                            course = course,
                            yearLevel = parsedYear
                        ) ?: Student(
                            id = studentId,
                            name = name,
                            course = course,
                            yearLevel = parsedYear
                        )
                        viewModel.updateStudent(updated)
                        onDone()
                    }
                }
            ) {
                Text("Save")
            }
        }
    }
}
