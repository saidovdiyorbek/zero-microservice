package com.example.payment_service

import java.math.BigDecimal
import java.util.Date

data class BuyRequest(
    val userId: Long,
    val courseId: Long,
    val price: BigDecimal,
)

data class CourseResponse(
    val id: Long,
    val title: String,
    val duration: String,
    val price: BigDecimal,
    val description: String? = null,
    val createdDate: Date?
)

data class UserResponse(
    val id: Long,
    val firstname: String,
    val lastname: String? = null,
    val phoneNumber: String,
    val status: Status
)

data class UserSubCourseRequest(
    val userId: Long,
    val courseId: Long,
)

data class BaseMessage(val code: Int?, val message: String? = null){
    companion object{
        var OK = BaseMessage(code = 0, message = "OK")
    }
}