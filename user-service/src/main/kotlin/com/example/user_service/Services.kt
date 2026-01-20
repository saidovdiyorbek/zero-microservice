package com.example.user_service

import org.springframework.stereotype.Service

interface UserService {
    fun create(request: UserCreateRequest)
    fun getOne(id: Long): UserResponse
    fun update(id: Long, request: UserUpdateRequest)
    fun delete(id: Long)
    fun register(register: RegisterRequest)
}

@Service
class UserServiceImpl(
    private val repository: UserRepository,
) : UserService {
    override fun create(request: UserCreateRequest) {
        repository.existsUserByPhoneNumberAndDeletedFalse(request.phoneNumber).takeIf { it }?.let {
            throw PhoneNumberAlreadyExists()
        }
        repository.save(User(
            firstName = request.firstname,
            lastName = request.lastname?.let { request.lastname ?: null },
            phoneNumber = request.phoneNumber,
            password = request.password,
        ))
    }

    override fun getOne(id: Long): UserResponse {
        repository.findByIdAndDeletedFalse(id)?.let { user ->
            return UserResponse(
                user.id!!,
                user.firstName,
                user.lastName?.let { user.firstName},
                user.phoneNumber,
                user.status
            )
        }
        throw UserNotFoundException()
    }

    override fun update(id: Long, request: UserUpdateRequest) {
        repository.findByIdAndDeletedFalse(id)?.let { user ->
            request.firstname?.let { user.firstName = it }
            request.lastname?.let { user.lastName = it }
            request.phoneNumber?.let { repository.existsUserByPhoneNumberAndDeletedFalse(it).takeIf { it }?.let {
                throw PhoneNumberAlreadyExists()
            }
                user.phoneNumber = it
            }
            request.password?.let { user.password = it }
            repository.save(user)
        }
    }

    override fun delete(id: Long) {
        repository.findByIdAndDeletedFalse(id)?.let {
            repository.trash(id)
        }
        throw UserNotFoundException()
    }

    override fun register(register: RegisterRequest) {
        repository.existsUserByPhoneNumberAndDeletedFalse(register.phoneNumber).takeIf { it }?.let {
            throw PhoneNumberAlreadyExists()
        }
        repository.save(User(
            firstName = register.firstname,
            lastName = register.lastname?.let { register.lastname ?: null },
            phoneNumber = register.phoneNumber,
            password = register.password,
        ))
    }

}