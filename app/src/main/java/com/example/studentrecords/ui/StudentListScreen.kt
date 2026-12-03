package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.util.validateStudent

// ui/StudentListScreen.kt (Member 3)
@Composable
fun StudentListScreen(viewModel: StudentViewModel, onAddClick: () -> Unit,
                      onStudentClick: (Int) -> Unit) {
    Text("TODO: Member 3 - student list")
}