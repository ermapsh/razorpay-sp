package com.ermapsh.razorpay.operations.settlement;

import com.ermapsh.razorpay.common.entity.Money;
import com.ermapsh.razorpay.operations.settlement.dto.BankTransferResult;

import java.util.UUID;

public interface BankTransferProcessor {
    BankTransferResult initiate(
            UUID settlementId,
            UUID merchantId,
            Money amount,
            String bankAccount,
            String ifsc
    );
}
