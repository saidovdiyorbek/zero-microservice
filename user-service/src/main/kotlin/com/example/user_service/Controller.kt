package com.example.user_service

import jakarta.validation.Valid
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/users")
class UserController(
    val service: UserService,
    ) {

    @PostMapping("")
    fun create(@Valid @RequestBody request: UserCreateRequest) = service.create(request)

    @GetMapping("/{id}")
    fun getOne(@PathVariable id: Long): UserResponse = service.getOne(id)

    @PutMapping("/{id}")
    fun update(@Valid @PathVariable id: Long, @RequestBody request: UserUpdateRequest) = service.update(id, request)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = service.delete(id)

    @PostMapping("/register")
    fun register(@Valid @RequestBody register: RegisterRequest) = service.register(register)
}