package com.engyi.s2_mad_lap1


data class Student(
    val id: String,
    val name: String,
    //this sign -->? mean optional
    val email: String?,
    val major: String
)

data class Course(
    val cId: String,
    val cName: String,
    val credit: Double
)

data class Enrollment(
    val sId: String,
    val cId: String
)