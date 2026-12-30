package com.shesebedeyti.viewmodel

import androidx.lifecycle.ViewModel
import com.shesebedeyti.model.ConflictItem
import com.shesebedeyti.model.PeriodSlot
import com.shesebedeyti.model.TimetableEntry
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TimetableViewModel : ViewModel() {

    val days = listOf("ሰኞ", "ማክሰኞ", "ረቡዕ", "ሐሙስ", "ዓርብ")

    private val _slots = MutableStateFlow(
        listOf(
            PeriodSlot(1, "1ኛ ክፍለ ጊዜ", "02:30", "03:10"),
            PeriodSlot(2, "2ኛ ክፍለ ጊዜ", "03:10", "03:50"),
            PeriodSlot(3, "3ኛ ክፍለ ጊዜ", "03:50", "04:30"),
            PeriodSlot(4, "ዕረፍት", "04:30", "04:45"),
            PeriodSlot(5, "4ኛ ክፍለ ጊዜ", "04:45", "05:25"),
            PeriodSlot(6, "5ኛ ክፍለ ጊዜ", "05:25", "06:05")
        )
    )
    val slots: StateFlow<List<PeriodSlot>> = _slots.asStateFlow()

    private val _entries = MutableStateFlow(
        listOf(
            TimetableEntry("ሰኞ", 1, "4ኛ ሀ", "አማርኛ", "መ/ር ሰይድ"),
            TimetableEntry("ሰኞ", 2, "4ኛ ለ", "ግብረገብ", "መ/ር ሰይድ"),
            TimetableEntry("ማክሰኞ", 1, "4ኛ ሀ", "ስነ ጥበባት", "መ/ር ሰይድ")
        )
    )
    val entries: StateFlow<List<TimetableEntry>> = _entries.asStateFlow()

    fun addEntry(entry: TimetableEntry) {
        _entries.value = _entries.value + entry
    }

    fun detectConflicts(): List<ConflictItem> {
        val grouped = _entries.value.groupBy { it.day to it.period }
        val conflicts = mutableListOf<ConflictItem>()
        grouped.forEach { (key, list) ->
            val byTeacher = list.groupBy { it.teacher }
            byTeacher.forEach { (teacher, tList) ->
                if (tList.size > 1) {
                    conflicts.add(
                        ConflictItem(
                            day = key.first,
                            period = key.second,
                            message = "$teacher በተመሳሳይ ሰዓት በ${tList.joinToString { it.gradeSection }} ተመድቧል"
                        )
                    )
                }
            }
        }
        return conflicts
    }
}
