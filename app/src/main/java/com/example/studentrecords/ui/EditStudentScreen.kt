package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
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
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(studentId) {
        val student = viewModel.getStudent(studentId)
        if (student != null) {
            loadedStudent = student
            name = student.name
            course = student.course
            yearText = student.yearLevel.toString()
        }
    }

    if (showDeleteDialog) {
        DeleteConfirmDialog(
            studentName = loadedStudent?.name ?: name,
            onConfirm = {
                loadedStudent?.let { viewModel.deleteStudent(it) }
                showDeleteDialog = false
                onDone()
            },
            onDismiss = {
                showDeleteDialog = false
            }
        )
    }

    EditStudentContent(
        name = name,
        onNameChange = { name = it },
        course = course,
        onCourseChange = { course = it },
        yearText = yearText,
        onYearChange = { yearText = it },
        errorMessage = errorMessage,
        onSave = {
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
        },
        onDelete = { showDeleteDialog = true },
        onCancel = onDone
    )
}

@Composable
fun EditStudentContent(
    name: String,
    onNameChange: (String) -> Unit,
    course: String,
    onCourseChange: (String) -> Unit,
    yearText: String,
    onYearChange: (String) -> Unit,
    errorMessage: String?,
    onSave: () -> Unit,
    onDelete: () -> Unit,
    onCancel: () -> Unit
) {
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
            onValueChange = onNameChange,
            label = { Text("Student Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = course,
            onValueChange = onCourseChange,
            label = { Text("Course") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = yearText,
            onValueChange = onYearChange,
            label = { Text("Year Level") },
            modifier = Modifier.fillMaxWidth()
        )

        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onSave,
                modifier = Modifier.weight(1f)
            ) {
                Text("Save")
            }

            OutlinedButton(
                onClick = onDelete,
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.error
                ),
                modifier = Modifier.weight(1f)
            ) {
                Text("Delete")
            }

            TextButton(
                onClick = onCancel,
                modifier = Modifier.weight(1f)
            ) {
                Text("Cancel")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EditStudentScreenPreview() {
    MaterialTheme {
        EditStudentContent(
            name = "John Doe",
            onNameChange = {},
            course = "BS Computer Science",
            onCourseChange = {},
            yearText = "3",
            onYearChange = {},
            errorMessage = null,
            onSave = {},
            onDelete = {},
            onCancel = {}
        )
    }
}
