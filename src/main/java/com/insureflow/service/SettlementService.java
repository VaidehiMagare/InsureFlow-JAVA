package com.insureflow.service;

import com.insureflow.entity.Claim;
import com.insureflow.entity.Policy;
import com.insureflow.entity.Settlement;
import com.insureflow.repository.ClaimRepository;
import com.insureflow.repository.SettlementRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class SettlementService {

    private final ClaimRepository claimRepository;
    private final SettlementRepository settlementRepository;


    public SettlementService(
            ClaimRepository claimRepository,
            SettlementRepository settlementRepository) {

        this.claimRepository = claimRepository;
        this.settlementRepository =
                settlementRepository;
    }


    public Settlement calculateSettlement(Long claimId) {

        // =====================================
        // 1. FIND CLAIM
        // =====================================

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Claim not found with ID: "
                                        + claimId));


        // =====================================
        // 2. CHECK CLAIM STATUS
        // =====================================

        if (!"APPROVED".equalsIgnoreCase(
                claim.getStatus())) {

            throw new RuntimeException(
                    "Settlement can only be created "
                    + "for an APPROVED claim.");
        }


        // =====================================
        // 3. GET POLICY
        // =====================================

        Policy policy = claim.getPolicy();


        if (policy == null) {

            throw new RuntimeException(
                    "Policy not found for claim.");
        }


        // =====================================
        // 4. APPROVED AMOUNT
        // =====================================

        BigDecimal claimAmount =
                claim.getClaimAmount();

        BigDecimal coverageAmount =
                policy.getCoverageAmount();


        BigDecimal approvedAmount =
                claimAmount.min(coverageAmount);


        // =====================================
        // 5. NON-COVERED AMOUNT
        // =====================================

        BigDecimal nonCoveredAmount =
                claimAmount
                        .subtract(approvedAmount)
                        .max(BigDecimal.ZERO);


        // =====================================
        // 6. DEDUCTIBLE
        // =====================================

        BigDecimal deductible =
                policy.getDeductible();

        if (deductible == null) {

            deductible = BigDecimal.ZERO;
        }


        // =====================================
        // 7. CO-PAY
        // =====================================

        BigDecimal copayPercentage =
                policy.getCopayPercentage();

        if (copayPercentage == null) {

            copayPercentage =
                    BigDecimal.ZERO;
        }


        BigDecimal copayAmount =
                approvedAmount
                        .multiply(copayPercentage)
                        .divide(
                                BigDecimal.valueOf(100),
                                2,
                                RoundingMode.HALF_UP);


        // =====================================
        // 8. FINAL SETTLEMENT
        // =====================================

        BigDecimal finalSettlementAmount =
                approvedAmount
                        .subtract(deductible)
                        .subtract(nonCoveredAmount)
                        .subtract(copayAmount)
                        .max(BigDecimal.ZERO);


        // =====================================
        // 9. CREATE / UPDATE SETTLEMENT
        // =====================================

        Settlement settlement =
                settlementRepository
                        .findByClaimClaimId(claimId)
                        .orElse(new Settlement());


        settlement.setClaim(claim);

        settlement.setApprovedAmount(
                approvedAmount);

        settlement.setDeductible(
                deductible);

        settlement.setNonCoveredAmount(
                nonCoveredAmount);

        settlement.setCopayAmount(
                copayAmount);

        settlement.setFinalSettlementAmount(
                finalSettlementAmount);

        settlement.setSettlementDate(
                LocalDate.now());

        settlement.setPaymentStatus(
                "PENDING");

        settlement.setCreatedAt(
                LocalDateTime.now());


        return settlementRepository.save(
                settlement);
    }
}