package com.example.course_service

import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/courses")
class CourseController(
    private val service: CourseService,
    private val userCourseService: UserCourseService
){
    @PostMapping("")
    fun create(@RequestBody request: CourseCreateRequest) = service.create(request)

    @GetMapping("/{id}")
    fun getOne(@PathVariable id: Long): CourseResponse = service.getOne(id)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody request: CourseUpdateRequest) = service.update(id, request)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = service.delete(id)

    //user course
    @PostMapping("/sub-course")
    fun subCourse(@RequestBody request: UserSubCourseRequest): Boolean = userCourseService.subCourse(request)

    @GetMapping("/course-bought-count/{courseId}")
    fun getCourseBoughtCount(@PathVariable courseId: Long): CourseBoughtCount = userCourseService.getCourseBoughtCount(courseId)
}