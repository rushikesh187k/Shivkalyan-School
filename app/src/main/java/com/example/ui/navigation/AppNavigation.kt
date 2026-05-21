package com.example.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.login.LoginScreen
import com.example.ui.admin.AdminDashboardScreen
import com.example.ui.student.StudentDashboardScreen
import com.example.ui.teacher.TeacherDashboardScreen
import com.example.ui.teacher.TeacherSetupProfileScreen
import com.example.ui.teacher.TeacherManageStudentsScreen
import com.example.ui.teacher.TeacherProfileDetailScreen
import com.example.ui.homework.HomeworkScreen
import com.example.ui.about.SchoolInfoScreen
import com.example.ui.parent.ParentDashboardScreen
import com.example.data.SchoolRepository

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { role ->
                    when (role) {
                        "Admin" -> navController.navigate("admin_dashboard")
                        "Teacher" -> {
                            val profile = SchoolRepository.loggedInTeacher.value
                            if (profile.isComplete) {
                                navController.navigate("teacher_dashboard")
                            } else {
                                navController.navigate("teacher_setup")
                            }
                        }
                        "Student" -> navController.navigate("student_dashboard")
                        "Parent" -> navController.navigate("parent_dashboard")
                    }
                }
            )
        }
        
        composable("teacher_setup") {
            TeacherSetupProfileScreen(
                onSetupDone = {
                    navController.navigate("teacher_dashboard") {
                        popUpTo("login") { inclusive = false }
                    }
                }
            )
        }

        composable("admin_dashboard") {
            AdminDashboardScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToSchoolInfo = { navController.navigate("school_info") }
            )
        }
        
        composable("student_dashboard") {
            StudentDashboardScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToSchoolInfo = { navController.navigate("school_info") },
                onNavigateToHomework = { navController.navigate("homework/Student") }
            )
        }
        
        composable("teacher_dashboard") {
            TeacherDashboardScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToSchoolInfo = { navController.navigate("school_info") },
                onNavigateToHomework = { navController.navigate("homework/Teacher") },
                onNavigateToManageStudents = { navController.navigate("teacher_manage_students") },
                onNavigateToProfileDetail = { navController.navigate("teacher_profile_detail") }
            )
        }

        composable("teacher_manage_students") {
            TeacherManageStudentsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable("teacher_profile_detail") {
            TeacherProfileDetailScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "homework/{role}",
            arguments = listOf(navArgument("role") { type = NavType.StringType })
        ) { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role") ?: "Student"
            HomeworkScreen(
                userRole = role,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("parent_dashboard") {
            ParentDashboardScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHomework = { navController.navigate("homework/Parent") }
            )
        }
        
        composable("school_info") {
            SchoolInfoScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
