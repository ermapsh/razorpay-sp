package com.ermapsh.razorpay.operations.settlement;

import com.ermapsh.razorpay.common.enums.SettlementStatus;
import com.ermapsh.razorpay.common.util.RandomizerUtil;
import com.ermapsh.razorpay.operations.entity.Settlement;
import com.ermapsh.razorpay.operations.repository.SettlementRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class SettlementCallbackSimulator {
    private final SettlementRepository settlementRepository;
    private final SettlementTransactionExecutor transactionExecutor;


    @Scheduled(fixedDelayString = "5000")
    public void processCallbacks() {
        List<Settlement> settlements = settlementRepository.findByStatus(SettlementStatus.TRANSFER_PENDING);

        if (settlements.isEmpty()) return;

        for (Settlement settlement : settlements) {
            simulateCallbacks(settlement);
        }
    }

    public void simulateCallbacks(Settlement settlement) {
        log.info("Init settlement callback for settlementId :{}", settlement.getId());
        String utrNumber = "UTR_" + RandomizerUtil.randomBase64(12);
        transactionExecutor.resolveTransfer(settlement.getId(),
                null, null);
    }
}
