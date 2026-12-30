package com.shesebedeyti.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shesebedeyti.model.TimetableEntry
import com.shesebedeyti.viewmodel.TimetableViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimetableHomeScreen(viewModel: TimetableViewModel) {
    val slots by viewModel.slots.collectAsState()
    val entries by viewModel.entries.collectAsState()
    var selectedTab by remember { mutableIntStateOf(0) }
    var gradeText by remember { mutableStateOf("4ኛ ሀ") }
    var subjectText by remember { mutableStateOf("አማርኛ") }
    var teacherText by remember { mutableStateOf("መ/ር ሰይድ") }
    var dayText by remember { mutableStateOf("ሰኞ") }
    var periodText by remember { mutableStateOf("3") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ሸ ሰ በዴይቲ — መርሐ ግብር") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }) {
                    Text("መርሐ ግብር", modifier = Modifier.padding(12.dp))
                }
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }) {
                    Text("ሰዓት", modifier = Modifier.padding(12.dp))
                }
                Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }) {
                    Text("ግጭት", modifier = Modifier.padding(12.dp))
                }
            }

            when (selectedTab) {
                0 -> {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = dayText,
                                onValueChange = { dayText = it },
                                label = { Text("ቀን") },
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = periodText,
                                onValueChange = { periodText = it },
                                label = { Text("ክ/ጊዜ") },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = gradeText,
                                onValueChange = { gradeText = it },
                                label = { Text("ክፍል") },
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = subjectText,
                                onValueChange = { subjectText = it },
                                label = { Text("ትምህርት") },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        OutlinedTextField(
                            value = teacherText,
                            onValueChange = { teacherText = it },
                            label = { Text("መምህር") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Button(
                            onClick = {
                                val p = periodText.toIntOrNull() ?: 1
                                viewModel.addEntry(
                                    TimetableEntry(dayText, p, gradeText, subjectText, teacherText)
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("መርሐ ግብር ጨምር")
                        }

                        LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(entries) { item ->
                                Card(modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text("${item.day} • ${item.period}ኛ ክ/ጊዜ • ${item.gradeSection}", style = MaterialTheme.typography.titleSmall)
                                        Text("${item.subject} — ${item.teacher}", style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                        }
                    }
                }

                1 -> {
                    LazyColumn(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(slots) { slot ->
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.padding(12.dp).fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(slot.label)
                                    Text("${slot.startTime} - ${slot.endTime}")
                                }
                            }
                        }
                    }
                }

                else -> {
                    val conflicts = viewModel.detectConflicts()
                    LazyColumn(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (conflicts.isEmpty()) {
                            item {
                                Text("ምንም የሰዓት ግጭት አልተገኘም።", modifier = Modifier.padding(12.dp))
                            }
                        } else {
                            items(conflicts) { c ->
                                Card(modifier = Modifier.fillMaxWidth()) {
                                    Text("${c.day} (${c.period}ኛ): ${c.message}", modifier = Modifier.padding(12.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
