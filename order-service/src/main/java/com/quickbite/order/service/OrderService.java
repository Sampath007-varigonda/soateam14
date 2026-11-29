
package com.quickbite.order.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.quickbite.order.client.PaymentClient;
import com.quickbite.order.model.Order;
import com.quickbite.order.model.PaymentRequest;
import com.quickbite.order.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final PaymentClient paymentClient;

    public OrderService(OrderRepository orderRepository,
                        PaymentClient paymentClient) {
        this.orderRepository = orderRepository;
        this.paymentClient = paymentClient;
    }

    public Order createOrder(Order order) {

        order.setStatus("PLACED");

        // Save order
        Order savedOrder = orderRepository.save(order);

        // Get selected payment method
        String paymentMethod = savedOrder.getPaymentMethod();

        if (paymentMethod == null || paymentMethod.isBlank()) {
            paymentMethod = "UPI";
        }

        // Prepare payment request
        PaymentRequest paymentRequest = new PaymentRequest(
                savedOrder.getId(),
                savedOrder.getUserId(),
                savedOrder.getTotalAmount(),
                paymentMethod
        );

        // Send payment request
        try {
            paymentClient.createPayment(paymentRequest);

        } catch (Exception e) {
            System.out.println("Payment Service Error:");
            e.printStackTrace();
            throw e;
        }

        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
