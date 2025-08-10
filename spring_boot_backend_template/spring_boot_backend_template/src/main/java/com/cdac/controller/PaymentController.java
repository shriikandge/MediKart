package com.cdac.controller;

import com.cdac.Entity.Payment;
import com.cdac.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public Payment make(@RequestBody Payment payment) {
        return paymentService.makePayment(payment);
    }

    @GetMapping("/{id}")
    public Payment get(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }
}
