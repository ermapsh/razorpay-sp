package com.ermapsh.razorpay.merchant.api;

import com.ermapsh.razorpay.common.dto.SettlementBankDetails;
import com.ermapsh.razorpay.common.dto.WebhookTarget;

import java.util.List;
import java.util.UUID;

public interface MerchantLookupService {

    List<WebhookTarget> getActiveConfigsForEvent(UUID merchantId, String eventType);

    List<UUID> listActiveMerchantIds();

    SettlementBankDetails getSettlementBankDetails(UUID merchantId);
}
