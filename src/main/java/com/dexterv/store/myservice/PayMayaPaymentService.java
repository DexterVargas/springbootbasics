package com.dexterv.store.myservice;

import com.dexterv.store.services.PaymentService;

public class PayMayaPaymentService implements PaymentService {

    @Override
    public void pay(double amount) {
        System.out.println("PayMaya Payment Service");
        System.out.println("Amount: " + amount);
    }
}
