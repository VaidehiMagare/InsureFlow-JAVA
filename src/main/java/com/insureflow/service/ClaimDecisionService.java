package com.insureflow.service;

import com.insureflow.dto.ClaimDecisionResponse;
import com.insureflow.entity.Claim;
import com.insureflow.entity.Policy;
import com.insureflow.repository.ClaimRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class ClaimDecisionService {

    private final ClaimRepository claimRepository;

    public ClaimDecisionService(ClaimRepository claimRepository) {
        this.claimRepository = claimRepository;
    }


    public ClaimDecisionResponse evaluateClaim(Long claimId) {

        // ------------------------------------
        // 1. Find Claim
        // ------------------------------------

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Claim not found with ID: " + claimId));


        Policy policy = claim.getPolicy();


        // ------------------------------------
        // Create Response
        // ------------------------------------

        ClaimDecisionResponse response =
                new ClaimDecisionResponse();

        response.setClaimId(claim.getClaimId());
        response.setClaimNumber(claim.getClaimNumber());

        response.setClaimAmount(
                claim.getClaimAmount());

        response.setCoverageAmount(
                policy.getCoverageAmount());


        // ------------------------------------
        // 2. CHECK POLICY ACTIVE
        // ------------------------------------

        boolean policyActive =
                isPolicyActive(policy);

        response.setPolicyActive(policyActive);


        if (!policyActive) {

            response.setDecision("REJECTED");

            response.setReason(
                    "Policy is not active or has expired.");

            claim.setStatus("REJECTED");
            claimRepository.save(claim);

            return response;
        }


        // ------------------------------------
        // 3. CHECK AMOUNT VALID
        // ------------------------------------

        BigDecimal claimAmount =
                claim.getClaimAmount();

        if (claimAmount == null ||
                claimAmount.compareTo(BigDecimal.ZERO) <= 0) {

            response.setAmountValid(false);

            response.setDecision("REJECTED");

            response.setReason(
                    "Claim amount must be greater than zero.");

            claim.setStatus("REJECTED");
            claimRepository.save(claim);

            return response;
        }

        response.setAmountValid(true);


        // ------------------------------------
        // 4. CHECK TREATMENT COVERAGE
        // ------------------------------------

        Boolean treatmentCovered =
                isTreatmentCovered(
                        claim.getTreatment(),
                        policy.getPlan());

        response.setTreatmentCovered(
                treatmentCovered);


        if (treatmentCovered == null) {

            response.setDecision("UNDER_REVIEW");

            response.setReason(
                    "Treatment coverage could not be determined.");

            claim.setStatus("UNDER_REVIEW");
            claimRepository.save(claim);

            return response;
        }


        if (!treatmentCovered) {

            response.setDecision("REJECTED");

            response.setReason(
                    "Treatment is not covered under the policy plan.");

            claim.setStatus("REJECTED");
            claimRepository.save(claim);

            return response;
        }


        // ------------------------------------
        // 5. CHECK COVERAGE AVAILABLE
        // ------------------------------------

        boolean coverageAvailable =
                claimAmount.compareTo(
                        policy.getCoverageAmount()) <= 0;

        response.setCoverageAvailable(
                coverageAvailable);


        if (!coverageAvailable) {

            response.setDecision("PARTIAL");

            response.setApprovedAmount(
                    policy.getCoverageAmount());

            response.setReason(
                    "Claim amount exceeds policy coverage. "
                    + "Only the available coverage amount can be approved.");

            claim.setStatus("APPROVED");
            claimRepository.save(claim);

            return response;
        }


        // ------------------------------------
        // 6. EVERYTHING PASSED
        // ------------------------------------

        response.setDecision("APPROVED");

        response.setApprovedAmount(
                claimAmount);

        response.setReason(
                "Claim satisfies policy, treatment, "
                + "coverage and amount requirements.");

        claim.setStatus("APPROVED");

        claimRepository.save(claim);

        return response;
    }


    // ========================================
    // POLICY ACTIVE CHECK
    // ========================================

    private boolean isPolicyActive(Policy policy) {

        if (policy == null) {
            return false;
        }

        if (!"ACTIVE".equalsIgnoreCase(
                policy.getStatus())) {

            return false;
        }

        LocalDate today = LocalDate.now();

        if (policy.getStartDate() != null &&
                today.isBefore(policy.getStartDate())) {

            return false;
        }

        if (policy.getExpiryDate() != null &&
                today.isAfter(policy.getExpiryDate())) {

            return false;
        }

        return true;
    }


    // ========================================
    // TREATMENT COVERAGE CHECK
    // ========================================

    private Boolean isTreatmentCovered(
            String treatment,
            String plan) {

        if (treatment == null ||
                treatment.isBlank() ||
                plan == null ||
                plan.isBlank()) {

            return null;
        }

        String treatmentText =
                treatment.toLowerCase();

        String planText =
                plan.toLowerCase();


        // Health Plus plan
        if (planText.contains("health plus")) {

            return treatmentText.contains("hospital")
                    || treatmentText.contains("surgery")
                    || treatmentText.contains("surgical")
                    || treatmentText.contains("consultation")
                    || treatmentText.contains("diagnostic")
                    || treatmentText.contains("appendix")
                    || treatmentText.contains("treatment");
        }


        // Basic Health plan
        if (planText.contains("basic")) {

            return treatmentText.contains("consultation")
                    || treatmentText.contains("diagnostic");
        }


        // Unknown plan
        return null;
    }
}