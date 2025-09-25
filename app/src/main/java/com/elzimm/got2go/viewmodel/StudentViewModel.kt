package com.elzimm.got2go.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.elzimm.got2go.database.Student
import com.elzimm.got2go.database.StudentDao
import com.elzimm.got2go.database.StudentRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudentViewModel(private val studentRepository: StudentRepository): ViewModel() {
    val allStudents: StateFlow<List<Student>> = studentRepository.allStudents.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun add(name: String) = viewModelScope.launch {
        studentRepository.add(name)
    }

    fun remove(student: Student) = viewModelScope.launch {
        studentRepository.remove(student)
    }

    fun mark(student: Student) = viewModelScope.launch {
        studentRepository.mark(student)
    }

    fun undo(student: Student) = viewModelScope.launch {
        studentRepository.undo(student)
    }

    fun reset(student: Student) = viewModelScope.launch {
        studentRepository.reset(student)
    }

    fun resetAll() = viewModelScope.launch {
        studentRepository.resetAll()
    }
}

class StudentViewModelFactory(private val repository: StudentRepository): ViewModelProvider.Factory {
    override fun <T: ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(StudentViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return StudentViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}