package com.example.ui.teacher

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.AssignmentInd
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.admin.DashboardCard
import com.example.ui.admin.DashboardItem
import com.example.data.SchoolRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeacherDashboardScreen(
    onNavigateBack: () -> Unit,
    onNavigateToSchoolInfo: () -> Unit,
    onNavigateToHomework: () -> Unit,
    onNavigateToManageStudents: () -> Unit,
    onNavigateToProfileDetail: () -> Unit,
    viewModel: TeacherViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val teacherProfile by viewModel.teacherProfile.collectAsState()
    val authTeacher by SchoolRepository.loggedInTeacher.collectAsState()
    
    val displayName = if (authTeacher.name.isNotEmpty()) authTeacher.name else (teacherProfile?.name ?: "Teacher")
    val displayClassroom = if (authTeacher.classroom.isNotEmpty()) authTeacher.classroom else "X-A, X-B"

    val menuItems = listOf(
        DashboardItem("Homework Center", Icons.Default.Book),
        DashboardItem("Manage Student IDs", Icons.Default.Group),
        DashboardItem("My Credentials", Icons.Default.AssignmentInd),
        DashboardItem("Mark Attendance", Icons.AutoMirrored.Filled.List),
        DashboardItem("School Info", Icons.Default.Info)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Teacher Portal", fontWeight = FontWeight.Bold) },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Welcome, $displayName",
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground,
                letterSpacing = (-0.5).sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Assigned Classroom: $displayClassroom",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(24.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(menuItems) { item ->
                    DashboardCard(
                        item = item,
                        onClick = {
                            when (item.title) {
                                "School Info" -> onNavigateToSchoolInfo()
                                "Homework Center" -> onNavigateToHomework()
                                "Manage Student IDs" -> onNavigateToManageStudents()
                                "My Credentials" -> onNavigateToProfileDetail()
                            }
                        }
                    )
                }
            }
        }
    }
}
