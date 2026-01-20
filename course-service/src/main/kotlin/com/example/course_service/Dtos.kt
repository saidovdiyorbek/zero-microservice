package com.example.course_service

import java.math.BigDecimal
import java.util.Date

data class CourseCreateRequest(
    val title: String,
    val duration: String,
    val price: BigDecimal,
    val description: String? = null,
)

data class CourseResponse(
    val id: Long,
    val title: String,
    val duration: String,
    val price: BigDecimal,
    val description: String? = null,
    val createdDate: Date?
)

data class CourseUpdateRequest(
    val title: String? = null,
    val duration: String? = null,
    val price: BigDecimal? = null,
    val description: String? = null,
)

//user course dto
data class UserSubCourseRequest(
    val userId: Long,
    val courseId: Long,
)

data class CourseBoughtCount(
    val title: String,
    val duration: String,
    val price: BigDecimal,
    val boughtCount: Int

)