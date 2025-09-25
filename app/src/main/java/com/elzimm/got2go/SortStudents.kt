package com.elzimm.got2go

import com.elzimm.got2go.database.Student
import com.elzimm.got2go.viewmodel.SortDir
import com.elzimm.got2go.viewmodel.SortType

fun sortStudentsList(students: List<Student>, sortDir: SortDir, sortType: SortType): List<Student> {
    val studentsCopy = students.toMutableList()
    when (sortType) {
        SortType.ALPHABETICAL -> {
            when (sortDir) {
                SortDir.ASCENDING -> studentsCopy.sortBy { it.name }
                SortDir.DESCENDING -> studentsCopy.sortByDescending { it.name }
            }
        }

        SortType.CHRONOLOGICAL -> {
            studentsCopy.sortWith(compareBy { student ->
                val lastTime = student.timestamps.lastOrNull()?.time
                when (sortDir) {
                    SortDir.ASCENDING -> lastTime ?: Long.MAX_VALUE
                    SortDir.DESCENDING -> lastTime ?: Long.MIN_VALUE
                }
            })
            if (sortDir == SortDir.DESCENDING) {
                studentsCopy.reverse()
            }
        }

        SortType.COUNT -> {
            when (sortDir) {
                SortDir.ASCENDING -> studentsCopy.sortBy { it.timestamps.size }
                SortDir.DESCENDING -> studentsCopy.sortByDescending { it.timestamps.size }
            }
        }
    }
    return studentsCopy
}