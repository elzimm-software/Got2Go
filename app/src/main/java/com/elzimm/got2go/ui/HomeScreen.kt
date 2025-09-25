package com.elzimm.got2go.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.elzimm.got2go.sortStudentsList
import com.elzimm.got2go.viewmodel.SortDirViewModel
import com.elzimm.got2go.viewmodel.SortTypeViewModel
import com.elzimm.got2go.viewmodel.StudentViewModel
import kotlinx.serialization.Serializable
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Serializable
object Home

@Composable
fun HomeScreen(
    sortDirViewModel: SortDirViewModel,
    sortTypeViewModel: SortTypeViewModel,
    studentViewModel: StudentViewModel,
    onNavigateToEditScreen: () -> Unit
) {
    val sortDir by sortDirViewModel.state.collectAsState()
    val sortType by sortTypeViewModel.state.collectAsState()

    val allStudentsFromDb by studentViewModel.allStudents.collectAsState()

    val sortedStudents = remember(allStudentsFromDb, sortDir, sortType) {
        sortStudentsList(
            allStudentsFromDb,
            sortDir,
            sortType
        )
    }

    Column {
        Row {
            Button(onClick = { onNavigateToEditScreen() }) {
                Text("EDIT") // TODO: make edit icon
            }
            SortBar(sortDirViewModel, sortTypeViewModel)
        }
        LazyColumn {
            items(
                items = sortedStudents,
                key = { student -> student.name }
            ) { student ->
                Row {
                    Text(student.name)
                    student.timestamps.lastOrNull()?.let { lastTime ->
                        Text(
                            "${
                                SimpleDateFormat("hh:mm a", Locale.getDefault()).format(
                                    Date(
                                        lastTime.time
                                    )
                                )
                            }"
                        )
                    }
                    Text(
                        "${student.timestamps.size}"
                    )
                    Button(onClick = { studentViewModel.mark(student) }) {
                        Text("MARK")
                    }
                }
            }
        }
    }
}