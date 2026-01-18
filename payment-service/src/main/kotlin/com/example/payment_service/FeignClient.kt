package com.example.payment_service

import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody

@FeignClient(name = "course-service", url = "\${services.hosts.course}")
interface CourseClient{
    @GetMapping("/courses/{id}")
    fun getCourse(@PathVariable id:Long) : CourseResponse

    @PostMapping("/courses/sub-course")
    fun subCourse(@RequestBody request: UserSubCourseRequest)
}

@FeignClient(name = "user-service", url = "\${services.hosts.user}")
interface UserClient{
    @GetMapping("/users/{id}")
    fun getUser(@PathVariable id: Long) : UserResponse
}