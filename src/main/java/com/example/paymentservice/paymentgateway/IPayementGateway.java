package com.example.paymentservice.paymentgateway;

public interface IPayementGateway {
    public String createPaymentLink(Long amount, String orderId, String phoneNumber, String name, String email);
}
