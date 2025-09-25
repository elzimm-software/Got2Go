package com.elzimm.got2go.database

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.forEach
import java.util.Calendar

class StudentRepository(
    private val studentDao: StudentDao
) {
    val allStudents: Flow<List<Student>> = studentDao.getAll()

    suspend fun add(name: String) {
        if (name.isNotBlank()) {
            studentDao.insert(Student(name = name, timestamps = emptyList()))
        }
    }

    suspend fun remove(student: Student) {
        studentDao.delete(student)
    }

    suspend fun mark(student: Student) {
        val updatedTimes = student.timestamps.toMutableList()
        updatedTimes.add(Calendar.getInstance().time)
        studentDao.update(student.copy(timestamps = updatedTimes))
    }

    suspend fun undo(student: Student) {
        val updatedTimes = student.timestamps.toMutableList()
        if (updatedTimes.isNotEmpty()) {
            updatedTimes.removeAt(updatedTimes.lastIndex)
            studentDao.update(student.copy(timestamps = updatedTimes))
        }
    }

    suspend fun reset(student: Student) {
        studentDao.update(student.copy(timestamps = emptyList()))
    }

    suspend fun resetAll() {
        studentDao.resetAll()
    }
}