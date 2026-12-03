package com.dagonjohnwinloyds.studentrecords.ui



import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.dagonjohnwinloyds.studentrecords.StudentViewModel

@Composable
fun EditStudentScreen(
    viewModel: StudentViewModel,
    studentId: Int,
    onDone: () -> Unit
) {
    Text("TODO: Member 4 - edit student $studentId")
}
