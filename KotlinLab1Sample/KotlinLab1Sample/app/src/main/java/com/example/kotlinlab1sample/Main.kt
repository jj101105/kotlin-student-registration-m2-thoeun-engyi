package com.example.kotlinlab1sample

import java.util.Scanner

val students = mutableListOf<Student>();
val courses = mutableListOf<Course>();
val enrollments = mutableListOf<Enrollment>();
val scanner = Scanner(System.`in`);

fun main(){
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

fun viewAllCourses() {

}

fun viewAllStudents() {
    TODO("Not yet implemented")
}

fun viewCourseStudents() {
    TODO("Not yet implemented")
}

fun enrollStudentInCourse() {
    TODO("Not yet implemented")
}

fun createCourse() {
    TODO("Not yet implemented")
}

fun registerStudent() {
    println("---------- NEW STUDENT REGISTRATION ----------")
    print("Enter Student ID: ")
    val id = scanner.nextLine()
    print("Enter Student Name: ")
    val name = scanner.nextLine()
    print("Enter Email (optional): ")
    val emailInput = scanner.nextLine().ifBlank { null }
    print("Enter Major: ")
    val major = scanner.nextLine()

    students.add(Student(id, name, emailInput, major))
    println("Student $name registered successfully!")
}

fun showMenu() {
    println("\n=== Student Course Registration System ===")
    println("1. Register New Student")
    println("2. Create New Course")
    println("3. Enroll Student in Course")
    println("4. View Students in a Course")
    println("5. View All Students")
    println("6. View All Courses")
    println("7. Exit")
}