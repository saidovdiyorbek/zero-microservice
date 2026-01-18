package com.example.course_service

enum class Status{
    ACTIVE, INACTIVE
}
enum class CourseStatus {
    ACTIVE, COMPLETED, REFUNDED
}

data class BaseMessage(val code: Int?, val message: String? = null){
    companion object{
        var OK = BaseMessage(code = 0, message = "OK")
    }
}

enum class ErrorCode(val code: Int, val message: String) {
    COURSE_TITLE_ALREADY_EXISTS(100, "COURSE_TITLE_ALREADY_EXISTS"),
    COURSE_NOT_FOUND_EXCEPTION(101, "COURSE_NOT_FOUND_EXCEPTION"),
}