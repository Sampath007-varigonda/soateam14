
package com.quickbite.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.quickbite.order.model.PaymentRequest;

@FeignClient(
    name = "payment-service",
    url = "http://localhost:8084"
)
public interface PaymentClient {

    @PostMapping("/api/payments")
    Object createPayment(@RequestBody PaymentRequest paymentRequest);
}
