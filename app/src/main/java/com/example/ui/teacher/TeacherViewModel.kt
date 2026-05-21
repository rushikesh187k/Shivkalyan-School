package com.example.ui.teacher

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AssignedClass(val name: String, val division: String)
data class TeacherProfile(val id: String, val name: String, val assignedClasses: List<AssignedClass>)

class TeacherViewModel : ViewModel() {
    private val _teacherProfile = MutableStateFlow<TeacherProfile?>(
        TeacherProfile(
            id = "t_001",
            name = "Mr. Sharma",
            assignedClasses = listOf(
                AssignedClass("X", "A"),
                AssignedClass("X", "B"),
                AssignedClass("IX", "C")
            )
        )
    )
    val teacherProfile: StateFlow<TeacherProfile?> = _teacherProfile.asStateFlow()

    // Mock Firestore Security Rules logic handled at the repository level:
    // When executing queries, we only filter by assigned classes:
    // db.collection("students").whereIn("class_division", assignedClasses.map { it.name + "-" + it.division })
}
