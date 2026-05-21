package com.example.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class HomeworkItem(
    val id: String,
    val subject: String,
    val title: String,
    val description: String,
    val className: String,
    val division: String,
    val dueDate: String
)

data class StudentItem(
    val id: String,
    val name: String,
    val className: String,
    val division: String,
    val rollNumber: String,
    val attendanceRate: String = "92%",
    val parentContact: String = "9876543210",
    val overallGrade: String = "A+",
    val birthday: String = "2010-08-15"
)

data class TeacherProfile(
    val name: String = "",
    val mobile: String = "",
    val birthday: String = "",
    val qualifications: String = "",
    val classroom: String = "",
    val hasPhoto: Boolean = false,
    val isComplete: Boolean = false
)

object SchoolRepository {
    // Shared list of homework
    private val _homeworkList = MutableStateFlow<List<HomeworkItem>>(
        listOf(
            HomeworkItem("h1", "Mathematics", "Solve Quadrants Chapter", "Solve exercises 3.1 to 3.4 in textbook", "X", "A", "25 May 2026"),
            HomeworkItem("h2", "Science", "Refraction Diagrams", "Draw ray diagrams for concave and convex lenses", "X", "B", "26 May 2026"),
            HomeworkItem("h3", "History", "French Revolution", "Write a 500-word essay on the causes of the revolution", "IX", "C", "28 May 2026")
        )
    )
    val homeworkList: StateFlow<List<HomeworkItem>> = _homeworkList.asStateFlow()

    // Shared list of students
    private val _studentList = MutableStateFlow<List<StudentItem>>(
        listOf(
            StudentItem("S001", "Bhagyshree Kadam", "X", "A", "15", "95%", "9123456780", "A+"),
            StudentItem("S002", "Rahul Sharma", "X", "A", "22", "88%", "9876543211", "B"),
            StudentItem("S003", "Aishwarya Patil", "X", "B", "03", "95%", "9876543212", "A"),
            StudentItem("S004", "Omkar Joshi", "IX", "C", "11", "90%", "9876543213", "B+")
        )
    )
    val studentList: StateFlow<List<StudentItem>> = _studentList.asStateFlow()

    // Logged in teacher's info (persistent for the app session)
    private val _loggedInTeacher = MutableStateFlow<TeacherProfile>(
        TeacherProfile(
            name = "", 
            mobile = "",
            birthday = "",
            qualifications = "",
            classroom = "",
            hasPhoto = false,
            isComplete = false
        )
    )
    val loggedInTeacher: StateFlow<TeacherProfile> = _loggedInTeacher.asStateFlow()

    fun updateTeacherProfile(profile: TeacherProfile) {
        _loggedInTeacher.value = profile
    }

    fun addHomework(subject: String, title: String, description: String, className: String, division: String, dueDate: String) {
        val newItem = HomeworkItem(
            id = "h${System.currentTimeMillis()}",
            subject = subject,
            title = title,
            description = description,
            className = className,
            division = division,
            dueDate = dueDate
        )
        _homeworkList.value = _homeworkList.value + newItem
    }

    fun uploadStudentNames(namesTxt: String, className: String, division: String) {
        val names = namesTxt.split(",").map { it.trim() }.filter { it.isNotEmpty() }
        val newStudents = names.mapIndexed { index, name ->
            val countInClass = _studentList.value.filter { it.className == className && it.division == division }.size
            val roll = (countInClass + index + 1).toString()
            StudentItem(
                id = "S${System.currentTimeMillis()}$index",
                name = name,
                className = className,
                division = division,
                rollNumber = roll
            )
        }
        _studentList.value = _studentList.value + newStudents
    }

    fun adjustStudentClass(studentId: String, newClass: String, newDiv: String) {
        _studentList.value = _studentList.value.map { student ->
            if (student.id == studentId) {
                student.copy(className = newClass, division = newDiv)
            } else {
                student
            }
        }
    }
}
