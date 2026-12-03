package com.example.studentrecords

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*


@Composable
fun StudentListScreen(viewModel: StudentViewModel, onAddClick: () -> Unit,
                      onStudentClick: (Int) -> Unit) {
    Text("TODO: Member 3 - student list")
}