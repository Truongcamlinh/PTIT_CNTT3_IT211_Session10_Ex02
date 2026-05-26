package com.ex02.controller;

import com.ex02.dto.PaymentRequest;
import com.ex02.entity.Order;
import com.ex02.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public Order pay(@Valid @RequestBody PaymentRequest request) {
        return paymentService.pay(request);
    }
}