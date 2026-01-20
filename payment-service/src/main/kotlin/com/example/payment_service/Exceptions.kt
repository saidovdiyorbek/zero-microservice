package com.example.payment_service

import com.fasterxml.jackson.databind.ObjectMapper
import feign.FeignException
import feign.Response
import feign.codec.ErrorDecoder
import org.springframework.context.MessageSource
import org.springframework.context.NoSuchMessageException
import org.springframework.context.i18n.LocaleContextHolder
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Component
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.io.IOException

@Component
class CustomErrorDecoder(
    private val objectMapper: ObjectMapper
) : ErrorDecoder {

    override fun decode(methodKey: String, response: Response): Exception {
        return try {
            val body = response.body()?.asInputStream()?.readBytes()?.toString(Charsets.UTF_8)

            if (body.isNullOrEmpty()) {
                return FeignClientException(
                    errorCode = response.status(),
                    errorMessage = "Unknown error occurred from ${extractServiceName(methodKey)}"
                )
            }

            // BaseMessage ga parse qilish
            val errorResponse = objectMapper.readValue(body, BaseMessage::class.java)

            // FeignClientException ga o'rash
            FeignClientException(
                errorCode = errorResponse.code,
                errorMessage = errorResponse.message ?: "Error from ${extractServiceName(methodKey)}"
            )

        } catch (e: IOException) {
            FeignClientException(
                errorCode = response.status(),
                errorMessage = "Error parsing response from ${extractServiceName(methodKey)}: ${e.message}"
            )
        } catch (e: Exception) {
            FeignClientException(
                errorCode = response.status(),
                errorMessage = "Unexpected error from ${extractServiceName(methodKey)}: ${e.message}"
            )
        }
    }

    // Methoddan service nomini ajratib olish (masalan: "UserFeignClient#getUserById(Long)")
    private fun extractServiceName(methodKey: String): String {
        return methodKey.substringBefore("#")
    }

}

class FeignClientException(
    val errorCode: Int?,
    val errorMessage: String?
) : RuntimeException(errorMessage) {

    fun toBaseMessage(): BaseMessage {
        return BaseMessage(code = errorCode, message = errorMessage)
    }
}

sealed class PaymentAppException(message: String? = null) : RuntimeException(message) {
    abstract fun errorType(): ErrorCode
}

class PaymentNotFoundException(message: String? = null) : PaymentAppException(message) {
    override fun errorType() = ErrorCode.PAYMENT_NOT_FOUND
}

class InsufficientBalanceException(message: String? = null) : PaymentAppException(message) {
    override fun errorType() = ErrorCode.INSUFFICIENT_BALANCE
}

class PaymentAlreadyProcessedException(message: String? = null) : PaymentAppException(message) {
    override fun errorType() = ErrorCode.PAYMENT_ALREADY_PROCESSED
}

// 5. Error Codes (faqat Payment service uchun)
enum class ErrorCode(val code: Int, val message: String) {
    PAYMENT_NOT_FOUND(200, "PAYMENT_NOT_FOUND"),
    INSUFFICIENT_BALANCE(201, "INSUFFICIENT_BALANCE"),
    PAYMENT_ALREADY_PROCESSED(202, "PAYMENT_ALREADY_PROCESSED"),
}

// 6. Exception Handler
@RestControllerAdvice
class PaymentExceptionHandler(
    private val messageSource: MessageSource
) {

    // Payment service ning o'z exceptionlari uchun
    @ExceptionHandler(PaymentAppException::class)
    fun handlePaymentAppException(ex: PaymentAppException): ResponseEntity<BaseMessage> {
        val locale = LocaleContextHolder.getLocale()
        val message = try {
            messageSource.getMessage(ex.errorType().toString(), null, locale)
        } catch (e: NoSuchMessageException) {
            ex.message ?: ex.errorType().toString().replace("_", " ").lowercase()
        }

        return ResponseEntity
            .badRequest()
            .body(BaseMessage(ex.errorType().code, message))
    }

    // Feign orqali kelgan xatolar uchun
    @ExceptionHandler(FeignClientException::class)
    fun handleFeignClientException(ex: FeignClientException): ResponseEntity<BaseMessage> {
        return ResponseEntity
            .badRequest()
            .body(ex.toBaseMessage())
    }
}
