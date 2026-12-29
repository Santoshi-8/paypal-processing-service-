package com.hulkhiretech.payment.controller;

import com.hulkhiretech.payment.service.interfaces.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/v1__paymentdb_setup_ddl.sql/payments")

public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public String createPayment() {
        log.info("POST/payments -create payment called");
        return paymentService.createPayment();
    }
     @PostMapping("/{id}/initiate")
     public String initiatePayment(
     @PathVariable String id) {
        log.info("POST/payments/{id}/initiate -initiate payment called" ,id );
        return "payment initiation process started: " + id;
    }

    @PostMapping("/{id}/capture")
    public String capturePayment(
            @PathVariable String id) {
        log.info("POST/payments/{id}/capture - capture payment called" ,id );
        return "payment capture process started: " + id;
    }

    @PatchMapping("/{id}/patch")
    public String patchPayment(
            @PathVariable String id) {
        log.info("POST/payments/{id}/patch - capture payment called" ,id );
        return "payment patch process started:" + id;
    }

}
