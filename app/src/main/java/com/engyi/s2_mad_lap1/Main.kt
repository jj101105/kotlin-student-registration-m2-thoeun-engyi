package com.engyi.s2_mad_lap1

import java.util.Scanner

val students = mutableListOf<Student>();
val courseList = mutableListOf<Course>();
val enrollments = mutableListOf<Enrollment>();
val scanner = Scanner(System.`in`);

fun main() {
    while (true) {
        println("\nPlease choose the option above:")
        showMenu()
        print("Enter choice (1-7): ")
        when (scanner.nextLine()) {
            "1" -> registerStudent()
            "2" -> createCourse()
            "3" -> enrollStudentInCourse()
            "4" -> viewCourseStudents()
            "5" -> viewAllStudents()
            "6" -> viewAllCourses()
            "7" -> {
                println("Goodbye!")
                return
            }

            else -> println("Invalid option. Try again.")
        }
    }
}

fun viewAllCourses() {
    println("===== Course List =====")
    if(courseList.isEmpty()){
        println("Did not have any courses yet!!")
        return
    }

    courseList.forEach{
        println("---------------------------------------------------------")

        println("ID: ${it.cId} / Name: ${it.cName} / Credits: ${it.credit}")
        println("\n---------------------------------------------------------")

}
}
fun viewAllStudents() {
    if(students.isEmpty()){
        println("Did not have any students yet!!")
        return
    }
    println("\n=====Student List=====")
    students.forEach{
        println("ID: ${it.id} / Name: ${it.name} / Email: ${it.email ?: "N/A"} / Major: ${it.major} ")
    }
}

fun viewCourseStudents() {
    if(courseList.isEmpty()){
        println("Did not have any courses yet!!")
        return
    }
    print("Enter Course ID to view students: ")
    val cId = scanner.nextLine().trim()

    val course = courseList.find { it.cId.trim().equals(cId, ignoreCase = true) }
    if(course == null){
        println("Course not found!!")
        return
    }

    val enrolledStudents = enrollments.filter { it.cId == cId }

    if(enrolledStudents.isEmpty()){
        println("No students enrolled in ${course.cName}.")
        return
    }

    println("\nStudents enrolled in ${course.cName}:")
    enrolledStudents.forEach { enrollment ->
        val student = students.find { it.id == enrollment.sId }
        if(student != null){
            println("ID: ${student.id} / Name: ${student.name} / Major: ${student.major} / Email: ${student.email ?: "N/A"}")
        }
    }
}
fun enrollStudentInCourse() {
    println("===== Enroll Student in Course =====")
    println("Enter student ID:")
    val sId = scanner.nextLine()
    val student = students.find {it.id == sId}
    if (student == null){
        println("Student not found!!")
        return
    }
    println("Enter course ID:")
    val cId = scanner.nextLine()
    val course = courseList.find {
        it.cId.trim().equals(cId, ignoreCase = true)
    }
    if(course == null){
        println(" Course not found!!")
        return
    }
    if(enrollments.any{it.sId==sId && it.cId==cId}){
        println("Student already enrolled in this course!!")
        return
    }
    enrollments.add(Enrollment(sId, cId))
    println("Enrollment successful!")
}

fun createCourse() {
   println("===== Create New Course =====");
    println("Enter the course ID:")
    val cId= scanner.nextLine()
    if (courseList.any { it.cId == cId }) {
        println("This course ID already exists!")
        return
    }
    println("Enter course name:")
    val cName = scanner.nextLine()
    println("Enter credits:")
    val credit = scanner.nextLine().toDoubleOrNull()
    if(credit == null){
        println("Invalid credit number!!")
        return
    }
courseList.add(Course(cId, cName, credit))
    println("Course $cName created successfully!")
    }

fun registerStudent() {
    println("---------- STUDENT REGISTRATION FORM ----------")

    print("Input Student ID: ")
    val id = scanner.nextLine()

    if (students.any { it.id == id }) {
        println("Student ID already exists!")
        return
    }
    print("Input Student Name: ")
    val name = scanner.nextLine()
    print("Enter Email (optional): ")
    val emailInput = scanner.nextLine().ifBlank { null }
    print("Input Student Major: ")
    val major = scanner.nextLine()

    students.add(Student(id, name, emailInput, major))
    println("Student $name registered successfully!")
}

fun showMenu() {
    println("=== Student Course Registration System ===")
    println("1. Register New Student")
    println("2. Create New Course")
    println("3. Enroll Student in Course")
    println("4. View Students in a Course")
    println("5. View All Students")
    println("6. View All Courses")
    println("7. Exit")
}


