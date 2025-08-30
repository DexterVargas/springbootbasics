package com.dexterv.store.services;

import com.dexterv.store.myservice.GcashPaymentService;
import com.dexterv.store.myservice.PayMayaPaymentService;

public class OrderService {
    private PaymentService paymentService;

    public OrderService( PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    public void payOrder(double amount) {
        paymentService.pay(amount);
    }

}
