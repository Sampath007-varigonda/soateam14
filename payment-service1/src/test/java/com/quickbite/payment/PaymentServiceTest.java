package com.quickbite.payment;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.quickbite.payment.model.Payment;
import com.quickbite.payment.repository.PaymentRepository;
import com.quickbite.payment.service.PaymentService;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentService paymentService;

    @Test
    void createPaymentTest() {
        Payment payment = new Payment();
        when(paymentRepository.save(payment)).thenReturn(payment);

        Payment result = paymentService.createPayment(payment);

        assertEquals("SUCCESS", result.getStatus());
        verify(paymentRepository).save(payment);
    }

    @Test
    void getAllPaymentsTest() {
        when(paymentRepository.findAll()).thenReturn(List.of(new Payment()));

        assertEquals(1, paymentService.getAllPayments().size());
    }

    @Test
    void getPaymentByIdTest() {
        Payment payment = new Payment();
        when(paymentRepository.findById(1L)).thenReturn(Optional.of(payment));

        assertSame(payment, paymentService.getPaymentById(1L));
    }

    @Test
    void getPaymentByIdNotFoundTest() {
        when(paymentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> paymentService.getPaymentById(99L));
    }

    @Test
    void updatePaymentStatusTest() {
        Payment payment = new Payment();
        when(paymentRepository.findById(1L)).thenReturn(Optional.of(payment));
        when(paymentRepository.save(payment)).thenReturn(payment);

        Payment result = paymentService.updatePaymentStatus(1L, "REFUNDED");

        assertEquals("REFUNDED", result.getStatus());
    }

    @Test
    void deletePaymentTest() {
        paymentService.deletePayment(1L);

        verify(paymentRepository).deleteById(1L);
    }
}