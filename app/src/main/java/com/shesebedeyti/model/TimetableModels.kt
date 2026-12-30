package com.shesebedeyti.model

data class PeriodSlot(
    val number: Int,
    val label: String,
    val startTime: String,
    val endTime: String
)

data class TimetableEntry(
    val day: String,
    val period: Int,
    val gradeSection: String,
    val subject: String,
    val teacher: String
)

data class ConflictItem(
    val day: String,
    val period: Int,
    val message: String
)
