package com.example.course_service

import org.springframework.stereotype.Service

interface CourseService {
    fun create(request: CourseCreateRequest)
    fun getOne(id: Long): CourseResponse
    fun update(id: Long, request: CourseUpdateRequest)
    fun delete(id: Long)
}

@Service
class CourseServiceImpl(
    private val repository: CourseRepository
) : CourseService {
    override fun create(request: CourseCreateRequest) {
        repository.existsCourseByTitleAndDeletedFalse(request.title).takeIf { it }?.let {
            throw CourseTitleAlreadyExists()
        }
        repository.save(Course(
            title = request.title,
            duration = request.duration,
            price = request.price,
            description = request.description?.let { request.description },
        ))
    }

    override fun getOne(id: Long): CourseResponse {
        repository.findByIdAndDeletedFalse(id)?.let { course ->
            return CourseResponse(
                id = course.id!!,
                title = course.title,
                duration = course.duration,
                price = course.price,
                description = course.description,
                createdDate = course.createdDate
            )
        }
        throw CourseNotFoundException()
    }

    override fun update(id: Long, request: CourseUpdateRequest) {
        repository.findByIdAndDeletedFalse(id)?.let { course ->
            request.title?.let {
                repository.existsCourseByTitleAndDeletedFalse(course.title).takeIf { it }?.let {
                    throw CourseTitleAlreadyExists()
                }
                course.title = request.title
            }
            request.duration?.let { course.duration = request.duration }
            request.price?.let { course.price = request.price }
            request.description?.let { course.description = request.description }
            repository.save(course)
        }
    }

    override fun delete(id: Long) {
        repository.findByIdAndDeletedFalse(id)?.let {
            repository.trash(id)
        }
        throw CourseNotFoundException()
    }
}

interface UserCourseService{
    fun subCourse(request: UserSubCourseRequest): Boolean
    fun getCourseBoughtCount(courseId: Long): CourseBoughtCount
}

@Service
class UserCourseServiceImpl(
    private val repository: UserCourseRepository,
    private val courseRepository: CourseRepository
) : UserCourseService {
    override fun subCourse(request: UserSubCourseRequest): Boolean {
        courseRepository.findByIdAndDeletedFalse(request.courseId)?.let { course ->
            repository.save(UserCourse(
                userId = request.userId,
                course = course,
                statusCourse = CourseStatus.ACTIVE
            ))
            return true
        }
        return false
    }

    override fun getCourseBoughtCount(courseId: Long): CourseBoughtCount {
        courseRepository.findByIdAndDeletedFalse(courseId)?.let { course ->
            val boughtCount = repository.getCourseBoughtCount(courseId)
            return CourseBoughtCount(
                course.title,
                course.duration,
                course.price,
                boughtCount
            )
        }
        throw CourseNotFoundException()
    }
}