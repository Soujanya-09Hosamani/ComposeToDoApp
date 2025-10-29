package com.example.to_doapp.db

import androidx.compose.ui.graphics.Color
import androidx.room.TypeConverter
import java.util.Date

class Converters {

    // from date -> Long
    @TypeConverter
    fun fromDate(date : Date) : Long{
        return date.time
    }

    // Long to Date
    @TypeConverter
    fun toDate(time : Long) : Date{
        return Date(time)
    }

    @TypeConverter
    fun fromColor(color: Color?): Long? {
        return color?.value?.toLong()
    }

    @TypeConverter
    fun toColor(value: Long?): Color? {
        return value?.let { Color(it.toULong()) }
    }
}