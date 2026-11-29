package com.quickbite.gateway;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GatewayController {

    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
                "service", "quickbite-api-gateway",
                "status", "UP",
                "routes", Map.of(
                        "auth", "/api/auth",
                        "restaurants", "/api/restaurants",
                        "menu", "/api/menu",
                        "orders", "/api/orders",
                        "payments", "/api/payments"
                )
        );
    }
}
