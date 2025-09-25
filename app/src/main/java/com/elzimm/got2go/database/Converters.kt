package com.elzimm.got2go.database

import androidx.room.TypeConverter
import java.util.Date

class Converters {
    @TypeConverter
    fun fromTimestampString(timestampString: String?): List<Date> {
        if (timestampString.isNullOrEmpty()) {
            return emptyList()
        }
        return timestampString.split(',').map {
            try {
                Date(it.toLong())
            } catch (e: NumberFormatException) {
                throw IllegalStateException("Invalid timestamp format")
            }
        }
    }

    @TypeConverter
    fun dateListToTimeStampString(dateList: List<Date>?): String? {
        if (dateList.isNullOrEmpty()) {
            return ""
        }
        return dateList.joinToString(",") {it.time.toString()}
    }
}