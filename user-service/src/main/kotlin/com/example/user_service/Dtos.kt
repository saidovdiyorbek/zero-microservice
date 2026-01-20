package com.example.user_service

import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

data class UserCreateRequest(
    val firstname: String,
    val lastname: String? = null,
    @field:Pattern(
        regexp = "^\\+998(90|91|93|94|95|97|98|99|33|50|88)\\d{7}$",
        message = "phone.number.regex"
    )
    val phoneNumber: String,
    @field:Size(min = 6, max = 30, message = "user.password.min.max")
    val password: String,
)

data class UserResponse(
    val id: Long,
    val firstname: String,
    val lastname: String? = null,
    val phoneNumber: String,
    val status: Status
)

data class UserUpdateRequest(
    val firstname: String? = null,
    val lastname: String? = null,
    @field:Pattern(
        regexp = "^\\+998(90|91|93|94|95|97|98|99|33|50|88)\\d{7}$",
        message = "phone.number.regex"
    )
    val phoneNumber: String? = null,
    @field:Size(min = 6, max = 30, message = "user.password.min.max")
    val password: String? = null,
)

data class RegisterRequest(
    val firstname: String,
    val lastname: String? = null,
    @field:Pattern(
        regexp = "^\\+998(90|91|93|94|95|97|98|99|33|50|88)\\d{7}$",
        message = "phone.number.regex"
    )
    val phoneNumber: String,
    @field:Size(min = 6, max = 30, message = "user.password.min.max")
    val password: String,
)