package com.example.ui.teacher

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Class
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.common.GlassCard
import com.example.data.SchoolRepository
import com.example.data.TeacherProfile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeacherSetupProfileScreen(
    onSetupDone: () -> Unit
) {
    val currentTeacher by SchoolRepository.loggedInTeacher.collectAsState()

    var birthday by remember { mutableStateOf("") }
    var qualifications by remember { mutableStateOf("") }
    var classroom by remember { mutableStateOf("") }
    var hasPhoto by remember { mutableStateOf(false) }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Complete Profile",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground,
                letterSpacing = (-0.5).sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Welcome, ${currentTeacher.name}. Please configure your teacher details.",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(32.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Photo Upload Mock Section
                    Box(
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape)
                            .background(if (hasPhoto) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f))
                            .clickable { hasPhoto = !hasPhoto },
                        contentAlignment = Alignment.Center
                    ) {
                        if (hasPhoto) {
                            Text(
                                "📸 Photo Added",
                                color = MaterialTheme.colorScheme.background,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.AddAPhoto,
                                contentDescription = "Add Photo",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(24.dp))

                    // Birthday Field
                    OutlinedTextField(
                        value = birthday,
                        onValueChange = { birthday = it },
                        label = { Text("Birthday (e.g. 15 Oct 1988)") },
                        leadingIcon = { Icon(Icons.Default.Cake, contentDescription = "Birthday") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.onBackground,
                            unfocusedBorderColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f)
                        )
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Qualifications (Education)
                    OutlinedTextField(
                        value = qualifications,
                        onValueChange = { qualifications = it },
                        label = { Text("Education / Qualifications") },
                        leadingIcon = { Icon(Icons.Default.School, contentDescription = "Qualifications") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.onBackground,
                            unfocusedBorderColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f)
                        )
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Classroom Assigned
                    OutlinedTextField(
                        value = classroom,
                        onValueChange = { classroom = it },
                        label = { Text("Assigned Classroom (e.g. X-A)") },
                        leadingIcon = { Icon(Icons.Default.Book, contentDescription = "Classroom") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.onBackground,
                            unfocusedBorderColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f)
                        )
                    )
                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = {
                            if (birthday.isNotEmpty() && qualifications.isNotEmpty() && classroom.isNotEmpty()) {
                                SchoolRepository.updateTeacherProfile(
                                    TeacherProfile(
                                        name = currentTeacher.name,
                                        mobile = currentTeacher.mobile,
                                        birthday = birthday,
                                        qualifications = qualifications,
                                        classroom = classroom,
                                        hasPhoto = hasPhoto,
                                        isComplete = true
                                    )
                                )
                                onSetupDone()
                            }
                        },
                        enabled = birthday.isNotEmpty() && qualifications.isNotEmpty() && classroom.isNotEmpty(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.onBackground,
                            contentColor = MaterialTheme.colorScheme.background,
                            disabledContainerColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f)
                        )
                    ) {
                        Text("Save & Complete Profile", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
