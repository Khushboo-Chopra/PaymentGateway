package com.example.paymentservice.services;

import com.example.paymentservice.paymentgateway.IPayementGateway;
import com.example.paymentservice.paymentgateway.PaymentGatewayChooserStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    @Autowired
    private PaymentGatewayChooserStrategy strategy;

    public String getPaymentLink(Long amount, String orderId, String phoneNumber, String name, String email) {
        IPayementGateway payementGateway = strategy.getBestPaymentGateway();
        return payementGateway.createPaymentLink(amount, orderId, phoneNumber, name, email);

    }
}
