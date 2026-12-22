package com.ticketrush.ticketrush.repository;
import com.ticketrush.ticketrush.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentRepository extends JpaRepository<Payment,Long> { }
