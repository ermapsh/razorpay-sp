package com.ermapsh.razorpay.operations.repository;

import com.ermapsh.razorpay.operations.entity.SettlementPayment;
import com.ermapsh.razorpay.operations.entity.SettlementPaymentId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SettlementPaymentRepository extends JpaRepository<SettlementPayment, SettlementPaymentId> {
}