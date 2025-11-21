package com.example.order;

import com.example.common.PaymentRequest;
import com.example.payment.PaymentService;

public class OrderService {

    public void placeOrder() {
        PaymentService service = new PaymentService();
        service.process(new PaymentRequest("ORD-001"));
    }
}
