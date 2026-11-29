package com.quickbite.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickbite.order.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}