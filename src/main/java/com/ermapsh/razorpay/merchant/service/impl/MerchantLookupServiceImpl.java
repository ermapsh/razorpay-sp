package com.ermapsh.razorpay.merchant.service.impl;

import com.ermapsh.razorpay.common.dto.SettlementBankDetails;
import com.ermapsh.razorpay.common.dto.WebhookTarget;
import com.ermapsh.razorpay.common.enums.MerchantStatus;
import com.ermapsh.razorpay.common.exception.ResourceNotFoundException;
import com.ermapsh.razorpay.merchant.api.MerchantLookupService;
import com.ermapsh.razorpay.merchant.entity.Merchant;
import com.ermapsh.razorpay.merchant.repository.MerchantRepository;
import com.ermapsh.razorpay.merchant.repository.MerchantWebhookConfigRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.encrypt.BytesEncryptor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class MerchantLookupServiceImpl implements MerchantLookupService {

    private final MerchantWebhookConfigRepository webhookConfigRepository;
    private final BytesEncryptor bytesEncryptor;
    private final MerchantRepository merchantRepository;

    @Override
    public List<WebhookTarget> getActiveConfigsForEvent(UUID merchantId, String eventType) {

        return webhookConfigRepository.findByMerchant_IdAndEnabledTrue(merchantId).stream().
                filter(config -> config.isSubscribedTo(eventType)).
                map(config -> {
                    byte[] cipherBytes = Base64.getDecoder().decode(config.getWebhookSecret());
                    byte[] decryptedSecretBytes = bytesEncryptor.decrypt(cipherBytes);
                    return new WebhookTarget(config.getId(), config.getTargetUrl(),
                            new String(decryptedSecretBytes, StandardCharsets.UTF_8)
                    );
                }).
                toList();
    }

    @Override
    public List<UUID> listActiveMerchantIds() {

        return merchantRepository.findByStatus(MerchantStatus.ACTIVE).stream()
                .map(m -> m.getId()).toList();
    }

    @Override
    public SettlementBankDetails getSettlementBankDetails(UUID merchantId) {
        Merchant merchant = merchantRepository.findById(merchantId).orElseThrow(
                ()-> new ResourceNotFoundException("No merchant found for: "+ merchantId)
        );

        return new SettlementBankDetails(
          merchant.getSettlementBankAccount(),
          merchant.getSettlementBankIFSC(),
          merchant.getSettlementBankAccountHolderName()
        );
    }
}
