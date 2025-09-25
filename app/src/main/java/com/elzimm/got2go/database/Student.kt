package com.elzimm.got2go.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "students")
data class Student (
    @PrimaryKey (autoGenerate = true) val uid: Int = 0,
    val name: String,
    val timestamps: List<Date>
)