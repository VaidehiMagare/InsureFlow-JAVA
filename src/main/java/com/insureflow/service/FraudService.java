package com.insureflow.service;

import com.insureflow.dto.FraudResponse;
import com.insureflow.entity.Claim;
import com.insureflow.entity.FraudAssessment;
import com.insureflow.entity.FraudRule;
import com.insureflow.entity.Policy;
import com.insureflow.repository.ClaimRepository;
import com.insureflow.repository.FraudAssessmentRepository;
import com.insureflow.repository.FraudRuleRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class FraudService {

    private final ClaimRepository claimRepository;
    private final FraudRuleRepository fraudRuleRepository;
    private final FraudAssessmentRepository fraudAssessmentRepository;


    public FraudService(
            ClaimRepository claimRepository,
            FraudRuleRepository fraudRuleRepository,
            FraudAssessmentRepository fraudAssessmentRepository) {

        this.claimRepository = claimRepository;
        this.fraudRuleRepository = fraudRuleRepository;
        this.fraudAssessmentRepository =
                fraudAssessmentRepository;
    }


    // =========================================
    // MAIN FRAUD ASSESSMENT METHOD
    // =========================================

    public FraudResponse assessClaim(Long claimId) {

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Claim not found with ID: " + claimId));


        Policy policy = claim.getPolicy();


        List<FraudRule> rules =
                fraudRuleRepository.findByActiveTrue();


        int totalScore = 0;

        List<String> triggeredRules =
                new ArrayList<>();


        // =====================================
        // RULE 1
        // High Claim Amount
        // =====================================

        if (isRuleTriggered(
                rules,
                "HIGH_CLAIM_AMOUNT")) {

            if (isHighClaimAmount(
                    claim,
                    policy)) {

                int score = getRuleScore(
                        rules,
                        "HIGH_CLAIM_AMOUNT");

                totalScore += score;

                triggeredRules.add(
                        "HIGH_CLAIM_AMOUNT");
            }
        }


        // =====================================
        // RULE 2
        // Claim Near Policy Start
        // =====================================

        if (isRuleTriggered(
                rules,
                "CLAIM_NEAR_POLICY_START")) {

            if (claimNearPolicyStart(
                    claim,
                    policy)) {

                int score = getRuleScore(
                        rules,
                        "CLAIM_NEAR_POLICY_START");

                totalScore += score;

                triggeredRules.add(
                        "CLAIM_NEAR_POLICY_START");
            }
        }


        // =====================================
        // RULE 3
        // Claim Near Policy Expiry
        // =====================================

        if (isRuleTriggered(
                rules,
                "CLAIM_NEAR_POLICY_EXPIRY")) {

            if (claimNearPolicyExpiry(
                    claim,
                    policy)) {

                int score = getRuleScore(
                        rules,
                        "CLAIM_NEAR_POLICY_EXPIRY");

                totalScore += score;

                triggeredRules.add(
                        "CLAIM_NEAR_POLICY_EXPIRY");
            }
        }


        // =====================================
        // RULE 4
        // High Claim / Coverage Ratio
        // =====================================

        if (isRuleTriggered(
                rules,
                "HIGH_CLAIM_TO_COVERAGE")) {

            if (highClaimToCoverage(
                    claim,
                    policy)) {

                int score = getRuleScore(
                        rules,
                        "HIGH_CLAIM_TO_COVERAGE");

                totalScore += score;

                triggeredRules.add(
                        "HIGH_CLAIM_TO_COVERAGE");
            }
        }


        // =====================================
        // RULE 5
        // Suspicious Treatment
        // =====================================

        if (isRuleTriggered(
                rules,
                "SUSPICIOUS_TREATMENT")) {

            if (suspiciousTreatment(claim)) {

                int score = getRuleScore(
                        rules,
                        "SUSPICIOUS_TREATMENT");

                totalScore += score;

                triggeredRules.add(
                        "SUSPICIOUS_TREATMENT");
            }
        }


        // =====================================
        // Keep score between 0 and 100
        // =====================================

        totalScore = Math.min(
                totalScore,
                100);


        // =====================================
        // Risk Level
        // =====================================

        String riskLevel =
                calculateRiskLevel(totalScore);


        // =====================================
        // Recommendation
        // =====================================

        String recommendation =
                generateRecommendation(riskLevel);


        // =====================================
        // Explanation
        // =====================================

        String explanation =
                generateExplanation(
                        totalScore,
                        riskLevel,
                        triggeredRules);


        // =====================================
        // Decision
        // =====================================

        String decision =
                generateDecision(riskLevel);


        // =====================================
        // Save Assessment
        // =====================================

        FraudAssessment assessment =
                fraudAssessmentRepository
                        .findByClaimClaimId(claimId)
                        .orElse(new FraudAssessment());


        assessment.setClaim(claim);

        assessment.setFraudScore(
                (double) totalScore);

        assessment.setRiskLevel(
                riskLevel);

        assessment.setDecision(
                decision);

        assessment.setRecommendation(
                recommendation);

        assessment.setExplanation(
                explanation);

        assessment.setRulesTriggered(
                String.join(
                        ", ",
                        triggeredRules));

        assessment.setAssessedAt(
                LocalDateTime.now());


        FraudAssessment savedAssessment =
                fraudAssessmentRepository.save(
                        assessment);


        return convertToResponse(
                savedAssessment,
                triggeredRules);
    }


    // =========================================
    // RULE CHECKS
    // =========================================


    private boolean isHighClaimAmount(
            Claim claim,
            Policy policy) {

        if (claim.getClaimAmount() == null ||
                policy.getCoverageAmount() == null) {

            return false;
        }

        return claim.getClaimAmount()
                .compareTo(
                        policy.getCoverageAmount()
                                .multiply(
                                        BigDecimal.valueOf(0.75)))
                > 0;
    }


    private boolean claimNearPolicyStart(
            Claim claim,
            Policy policy) {

        if (claim.getClaimDate() == null ||
                policy.getStartDate() == null) {

            return false;
        }

        long days = java.time.temporal.ChronoUnit
                .DAYS
                .between(
                        policy.getStartDate(),
                        claim.getClaimDate());

        return days >= 0 && days <= 30;
    }


    private boolean claimNearPolicyExpiry(
            Claim claim,
            Policy policy) {

        if (claim.getClaimDate() == null ||
                policy.getExpiryDate() == null) {

            return false;
        }

        long days = java.time.temporal.ChronoUnit
                .DAYS
                .between(
                        claim.getClaimDate(),
                        policy.getExpiryDate());

        return days >= 0 && days <= 30;
    }


    private boolean highClaimToCoverage(
            Claim claim,
            Policy policy) {

        if (claim.getClaimAmount() == null ||
                policy.getCoverageAmount() == null ||
                policy.getCoverageAmount()
                        .compareTo(BigDecimal.ZERO) <= 0) {

            return false;
        }

        return claim.getClaimAmount()
                .compareTo(
                        policy.getCoverageAmount()
                                .multiply(
                                        BigDecimal.valueOf(0.90)))
                >= 0;
    }


    private boolean suspiciousTreatment(
            Claim claim) {

        if (claim.getTreatment() == null) {
            return false;
        }

        String treatment =
                claim.getTreatment()
                        .toLowerCase();

        return treatment.contains("experimental")
                || treatment.contains("unusual")
                || treatment.contains("alternative");
    }


    // =========================================
    // GET RULE SCORE
    // =========================================

    private int getRuleScore(
            List<FraudRule> rules,
            String ruleCode) {

        return rules.stream()
                .filter(rule ->
                        ruleCode.equals(
                                rule.getRuleCode()))
                .map(FraudRule::getScore)
                .findFirst()
                .orElse(0);
    }


    private boolean isRuleTriggered(
            List<FraudRule> rules,
            String ruleCode) {

        return rules.stream()
                .anyMatch(rule ->
                        ruleCode.equals(
                                rule.getRuleCode()));
    }


    // =========================================
    // RISK LEVEL
    // =========================================

    private String calculateRiskLevel(
            int score) {

        if (score <= 30) {
            return "LOW";
        }

        if (score <= 60) {
            return "MEDIUM";
        }

        if (score <= 80) {
            return "HIGH";
        }

        return "CRITICAL";
    }


    // =========================================
    // RECOMMENDATION
    // =========================================

    private String generateRecommendation(
            String riskLevel) {

        return switch (riskLevel) {

            case "LOW" ->
                    "Proceed with normal claim processing.";

            case "MEDIUM" ->
                    "Perform additional verification.";

            case "HIGH" ->
                    "Manual investigation recommended.";

            case "CRITICAL" ->
                    "Hold claim and perform detailed fraud investigation.";

            default ->
                    "Manual review required.";
        };
    }


    // =========================================
    // DECISION
    // =========================================

    private String generateDecision(
            String riskLevel) {

        return switch (riskLevel) {

            case "LOW" ->
                    "PROCEED";

            case "MEDIUM" ->
                    "VERIFY";

            case "HIGH", "CRITICAL" ->
                    "INVESTIGATE";

            default ->
                    "UNDER_REVIEW";
        };
    }


    // =========================================
    // EXPLANATION
    // =========================================

    private String generateExplanation(
            int score,
            String riskLevel,
            List<String> rules) {

        if (rules.isEmpty()) {

            return "No configured fraud rules were triggered.";
        }

        return "Fraud score: "
                + score
                + "/100. Risk level: "
                + riskLevel
                + ". Triggered rules: "
                + String.join(", ", rules);
    }


    // =========================================
    // ENTITY → RESPONSE
    // =========================================

    private FraudResponse convertToResponse(
            FraudAssessment assessment,
            List<String> triggeredRules) {

        FraudResponse response =
                new FraudResponse();

        response.setAssessmentId(
                assessment.getAssessmentId());

        response.setClaimId(
                assessment.getClaim()
                        .getClaimId());

        response.setClaimNumber(
                assessment.getClaim()
                        .getClaimNumber());

        response.setFraudScore(
                assessment.getFraudScore());

        response.setRiskLevel(
                assessment.getRiskLevel());

        response.setDecision(
                assessment.getDecision());

        response.setRecommendation(
                assessment.getRecommendation());

        response.setRulesTriggered(
                triggeredRules);

        response.setExplanation(
                assessment.getExplanation());

        response.setAssessedAt(
                assessment.getAssessedAt());

        return response;
    }
}