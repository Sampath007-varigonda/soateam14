
package com.quickbite.gateway;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions.lb;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.rewritePath;

@Configuration
public class GatewayRoutes {

    // AUTH SERVICE
    @Bean
    public RouterFunction<ServerResponse> authRoute() {
        return route("auth-service")
                .GET("/api/auth/**", http())
                .POST("/api/auth/**", http())
                .PUT("/api/auth/**", http())
                .DELETE("/api/auth/**", http())
                .filter(lb("auth-service"))
                .build();
    }

    // RESTAURANT SERVICE
    @Bean
    public RouterFunction<ServerResponse> restaurantRoute() {
        return route("restaurant-service")
                .GET("/api/restaurants/**", http())
                .POST("/api/restaurants/**", http())
                .PUT("/api/restaurants/**", http())
                .DELETE("/api/restaurants/**", http())
                .filter(lb("restaurant-service"))
                .build();
    }

    // MENU SERVICE
    @Bean
    public RouterFunction<ServerResponse> menuRoute() {
        return route("menu-service")
                .GET("/api/menu/**", http())
                .POST("/api/menu/**", http())
                .PUT("/api/menu/**", http())
                .DELETE("/api/menu/**", http())
                .filter(lb("restaurant-service"))
                .build();
    }

    // ORDER SERVICE
    @Bean
    public RouterFunction<ServerResponse> orderRoute() {
        return route("order-service")
                .GET("/api/orders/**", http())
                .POST("/api/orders/**", http())
                .PUT("/api/orders/**", http())
                .DELETE("/api/orders/**", http())
                .filter(lb("order-service"))
                .build();
    }

    // PAYMENT SERVICE
    @Bean
    public RouterFunction<ServerResponse> paymentRoute() {
        return route("payment-service")
                .GET("/api/payments/**", http())
                .POST("/api/payments/**", http())
                .PUT("/api/payments/**", http())
                .DELETE("/api/payments/**", http())
                .filter(lb("payment-service"))
                .build();
    }

    // ORDER SERVICE SWAGGER DOCUMENTATION
    @Bean
    public RouterFunction<ServerResponse> orderDocsRoute() {
        return route("order-service-docs")
                .GET("/order-service/v3/api-docs", http())
                .before(rewritePath(
                        "/order-service/v3/api-docs",
                        "/v3/api-docs"
                ))
                .filter(lb("order-service"))
                .build();
    }
}
