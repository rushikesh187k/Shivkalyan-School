package com.example.ui.teacher

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Class
import androidx.compose.material.icons.filled.ContactPage
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.common.GlassCard
import com.example.data.SchoolRepository
import com.example.data.StudentItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeacherManageStudentsScreen(
    onNavigateBack: () -> Unit
) {
    val students by SchoolRepository.studentList.collectAsState()

    var bulkNamesInput by remember { mutableStateOf("") }
    var selectedClassInput by remember { mutableStateOf("X") }
    var selectedDivInput by remember { mutableStateOf("A") }

    val classes = listOf("IX", "X", "XI", "XII")
    val divisions = listOf("A", "B", "C")

    var expandedStudentId by remember { mutableStateOf<String?>(null) }
    var showAdjustDialog by remember { mutableStateOf<StudentItem?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Manage Students & IDs", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Bulk upload widget
            item {
                Text(
                    text = "Bulk Student Upload",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Add student names separated by commas:",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedTextField(
                            value = bulkNamesInput,
                            onValueChange = { bulkNamesInput = it },
                            placeholder = { Text("e.g. Ram Patil, Seema Deshmukh, Rohan Joshi") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            maxLines = 3,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.onBackground,
                                unfocusedBorderColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f)
                            )
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Class selector
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Class", fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha=0.6f))
                                Row {
                                    classes.forEach { cls ->
                                        Box(
                                            modifier = Modifier
                                                .padding(2.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(if (selectedClassInput == cls) MaterialTheme.colorScheme.onBackground else Color.Transparent)
                                                .clickable { selectedClassInput = cls }
                                                .padding(horizontal = 6.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = cls,
                                                color = if (selectedClassInput == cls) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onBackground,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }

                            // Division selector
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Division", fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha=0.6f))
                                Row {
                                    divisions.forEach { div ->
                                        Box(
                                            modifier = Modifier
                                                .padding(2.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(if (selectedDivInput == div) MaterialTheme.colorScheme.onBackground else Color.Transparent)
                                                .clickable { selectedDivInput = div }
                                                .padding(horizontal = 6.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = div,
                                                color = if (selectedDivInput == div) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onBackground,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = {
                                if (bulkNamesInput.isNotEmpty()) {
                                    SchoolRepository.uploadStudentNames(bulkNamesInput, selectedClassInput, selectedDivInput)
                                    bulkNamesInput = ""
                                }
                            },
                            enabled = bulkNamesInput.isNotEmpty(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.onBackground,
                                contentColor = MaterialTheme.colorScheme.background,
                                disabledContainerColor = MaterialTheme.colorScheme.onBackground.copy(alpha=0.2f)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Upload Students")
                            Spacer(Modifier.width(8.dp))
                            Text("Upload Student Names & Auto ID", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Student list and ID Section
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Student database & Class Adjustment",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            items(students) { student ->
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            expandedStudentId =
                                if (expandedStudentId == student.id) null else student.id
                        }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.ContactPage, contentDescription = "ID Card", tint = MaterialTheme.colorScheme.onSurface)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = student.name,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Class: ${student.className}-${student.division}  |  Roll No: ${student.rollNumber}",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.61f)
                                )
                            }
                            IconButton(onClick = { showAdjustDialog = student }) {
                                Icon(Icons.Default.Class, contentDescription = "Adjust Class")
                            }
                        }

                        if (expandedStudentId == student.id) {
                            Spacer(modifier = Modifier.height(14.dp))
                            Divider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            // Virtual details card / Student ID fields
                            Text("STUDENT OFFICIAL ID CARD", fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp, color = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column {
                                    Text("REG ID", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                    Text(student.id, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                                }
                                Column {
                                    Text("PARENT CONTACT", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                    Text("+91 ${student.parentContact}", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column {
                                    Text("ATTENDANCE", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                    Text(student.attendanceRate, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                                }
                                Column {
                                    Text("OVERALL GRADE", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                    Text(student.overallGrade, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Dynamic Class & Division Adjustment Dialog
    showAdjustDialog?.let { student ->
        var tempClass by remember { mutableStateOf(student.className) }
        var tempDiv by remember { mutableStateOf(student.division) }

        AlertDialog(
            onDismissRequest = { showAdjustDialog = null },
            title = { Text("Reassign Class & Division", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("Select a new class destination for ${student.name}:")
                    
                    Column {
                        Text("Class:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            classes.forEach { cls ->
                                FilterChip(
                                    selected = tempClass == cls,
                                    onClick = { tempClass = cls },
                                    label = { Text(cls) }
                                )
                            }
                        }
                    }

                    Column {
                        Text("Division:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            divisions.forEach { div ->
                                FilterChip(
                                    selected = tempDiv == div,
                                    onClick = { tempDiv = div },
                                    label = { Text(div) }
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        SchoolRepository.adjustStudentClass(student.id, tempClass, tempDiv)
                        showAdjustDialog = null
                    }
                ) {
                    Text("Reassign", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAdjustDialog = null }) {
                    Text("Cancel", color = MaterialTheme.colorScheme.onSurface.copy(alpha=0.6f))
                }
            },
            shape = RoundedCornerShape(20.dp),
            containerColor = MaterialTheme.colorScheme.surface
        )
    }
}
