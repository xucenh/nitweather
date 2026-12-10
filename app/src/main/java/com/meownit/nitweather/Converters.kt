package com.meownit.nitweather

import androidx.room.TypeConverter
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class Converters {
    @TypeConverter
    fun fromDoubleList(list: List<Double>?): String? {
        return list?.let { Json.encodeToString(it) }
    }

    @TypeConverter
    fun toDoubleList(value: String?): List<Double> {
        return value?.let { Json.decodeFromString(it) } ?: emptyList()
    }

    @TypeConverter
    fun fromIntList(list: List<Int>?): String? {
        return list?.let { Json.encodeToString(it) }
    }

    @TypeConverter
    fun toIntList(value: String?): List<Int> {
        return value?.let { Json.decodeFromString(it) } ?: emptyList()
    }

    @TypeConverter
    fun fromStringList(list: List<String>?): String? {
        return list?.let { Json.encodeToString(it) }
    }

    @TypeConverter
    fun toStringList(value: String?): List<String> {
        return value?.let { Json.decodeFromString(it) } ?: emptyList()
    }
}
