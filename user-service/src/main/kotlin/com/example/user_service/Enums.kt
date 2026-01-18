package com.example.user_service

enum class Status{
    ACTIVE, INACTIVE
}

data class BaseMessage(val code: Int?, val message: String? = null){
    companion object{
        var OK = BaseMessage(code = 0, message = "OK")
    }
}

enum class ErrorCode(val code: Int, val message: String) {
    PHONE_NUMBER_ALREADY_EXISTS(100, "PHONE_NUMBER_ALREADY_EXISTS"),
    USER_NOT_FOUND_EXCEPTION(101, "USER_NOT_FOUND_EXCEPTION"),
}