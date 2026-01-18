package com.example.payment_service

import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/payments")
class PaymentsController(
    private val service: PaymentService
) {
    @PostMapping("/buy")
    fun buy(@RequestBody request: BuyRequest) = service.buy(request)
}