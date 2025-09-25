package com.elzimm.got2go.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.elzimm.got2go.database.Student
import com.elzimm.got2go.sortStudentsList
import com.elzimm.got2go.viewmodel.SortDirViewModel
import com.elzimm.got2go.viewmodel.SortTypeViewModel
import com.elzimm.got2go.viewmodel.StudentViewModel
import kotlinx.coroutines.flow.first
import kotlinx.serialization.Serializable

@Serializable
object Edit

@Composable
fun EditScreen(
    sortDirViewModel: SortDirViewModel,
    sortTypeViewModel: SortTypeViewModel,
    studentViewModel: StudentViewModel,
    onNavigateToHomeScreen: () -> Unit
) {
    val sortDir by sortDirViewModel.state.collectAsState()
    val sortType by sortTypeViewModel.state.collectAsState()
    val allStudentsFromDb by studentViewModel.allStudents.collectAsState()

    var showAddStudentDialog by rememberSaveable { mutableStateOf(false) }
    var newStudentName by rememberSaveable { mutableStateOf("") }

    var showConfirmDialog by rememberSaveable { mutableStateOf(false) }
    var confirmTitle by rememberSaveable { mutableStateOf("") }
    var confirmBody by rememberSaveable { mutableStateOf("") }
    var confirmType by rememberSaveable { mutableStateOf(ConfirmDialogActionType.NONE) }

    var onConfirmedAction by remember {mutableStateOf<() -> Unit>({})}

    val sortedStudents = remember(allStudentsFromDb, sortDir, sortType) {
        sortStudentsList(
            allStudentsFromDb,
            sortDir,
            sortType
        )
    }

    if (showAddStudentDialog) {
        AddStudentDialog(
            currentName = newStudentName,
            onNameChange = { newStudentName = it },
            onConfirm = {
                studentViewModel.add(newStudentName.trim())
                newStudentName = ""
                showAddStudentDialog = false
            },
            onDismiss = {
                newStudentName = ""
                showAddStudentDialog = false
            }
        )
    }

    var confirmedStudent: Int = 0

    if (showConfirmDialog) {
        ConfirmDialog(
            title = confirmTitle,
            body = confirmBody,
            confirmText = "Yes",
            dismissText = "No",
            onConfirm = {
                onConfirmedAction()
                showConfirmDialog = false
            },
            onDismiss = {showConfirmDialog = false}
        )
    }

    Column {
        Row {
            Button(onClick = { onNavigateToHomeScreen() }) {
                Text("HOME")
            }
            SortBar(sortDirViewModel, sortTypeViewModel)
        }
        LazyColumn {
            item {
                Row {
                    Button(onClick = {
                        newStudentName = ""
                        showAddStudentDialog = true
                    }) {
                        Text("Add Student")
                    }
                    Button(onClick = {
                        confirmTitle = "Confirm Reset All"
                        confirmBody = "Are you sure you want to reset all?"
                        confirmType = ConfirmDialogActionType.RESET_ALL
                        onConfirmedAction = { studentViewModel.resetAll()}
                        showConfirmDialog = true
                    }) {
                        Text("Reset All")
                    }
                }
            }
            items(
                items = sortedStudents,
                key = { student -> student.name }
            ) { student ->
                Row {
                    Text(student.name)
                    Button(onClick = {
                        confirmTitle = "Confirm Undo"
                        confirmBody = "Are you sure you want to undo ${student.name}?"
                        onConfirmedAction = {studentViewModel.undo(student)}
                        showConfirmDialog = true
                    }) {
                        Text("UNDO")
                    }
                    Button(onClick = {
                        confirmTitle = "Confirm Reset"
                        confirmBody = "Are you sure you want to reset ${student.name}?"
                        onConfirmedAction = {studentViewModel.reset(student)}
                        showConfirmDialog = true
                    }) {
                        Text("RESET")
                    }
                    Button(onClick = {
                        confirmTitle = "Confirm Remove"
                        confirmBody = "Are you sure you want to remove ${student.name}?"
                        onConfirmedAction = {studentViewModel.remove(student)}
                        showConfirmDialog = true
                    }) {
                        Text("REMOVE")
                    }
                }
            }
        }
    }
}