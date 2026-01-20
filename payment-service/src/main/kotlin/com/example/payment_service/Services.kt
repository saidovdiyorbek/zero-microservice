package com.example.payment_service

import org.springframework.stereotype.Service

interface PaymentService {
    fun buy(request: BuyRequest)
}

@Service
class PaymentServiceImpl(
    private val repository: PaymentRepository,
    private val courseClient: CourseClient,
    private val userClient: UserClient,
) : PaymentService {
    override fun buy(request: BuyRequest) {
        try {
            val user = userClient.getUser(request.userId)
            val course = courseClient.getCourse(request.courseId)

            if (user != null && course != null) {
                courseClient.subCourse(UserSubCourseRequest(
                    request.userId,
                    request.courseId,
                ))

                repository.save(Payment(
                    user.id,
                    course.id,
                    course.price,
                    PaymentStatus.ACCEPTED
                ))
            }
        }catch (e: FeignClientException){
            throw e
        }



    }

}