package com.quickbite.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickbite.payment.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}