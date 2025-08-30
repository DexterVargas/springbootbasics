package com.dexterv.store.myservice;

import com.dexterv.store.services.PaymentService;

public class GcashPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Gcash Payment Service");
        System.out.println("Amount: " + amount);
    }
}
