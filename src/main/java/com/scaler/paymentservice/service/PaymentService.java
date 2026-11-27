package com.scaler.paymentservice.service;

import com.scaler.paymentservice.gateways.RazorpayGateway;
import com.scaler.paymentservice.repositories.PaymentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepo paymentRepo;
    private final RazorpayGateway razorpayGateway;



}
