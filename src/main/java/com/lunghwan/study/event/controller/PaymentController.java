package com.lunghwan.study.event.controller;

import com.lunghwan.study.event.dto.Member;
import com.lunghwan.study.event.serivce.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/payment")
    public ResponseEntity<?> payment(@RequestBody Member member) {
        return paymentService.payment(member);
    }
}