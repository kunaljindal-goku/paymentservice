package com.scaler.paymentservice.gateways;

import com.scaler.paymentservice.models.Payment;

public interface PaymentGateway {

    String name();

    GatewayLink createLink(Payment payment);

    GatewayState fetchState(Payment payment);
}
