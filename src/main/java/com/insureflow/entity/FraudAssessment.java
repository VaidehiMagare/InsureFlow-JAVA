package com.insureflow.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fraud_assessment")
public class FraudAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assessment_id")
    private Long assessmentId;


    @OneToOne
    @JoinColumn(name = "claim_id", nullable = false)
    private Claim claim;


    @Column(name = "fraud_score")
    private Double fraudScore;


    @Column(name = "risk_level")
    private String riskLevel;


    private String decision;


    private String explanation;


    private String recommendation;


    @Column(name = "rules_triggered")
    private String rulesTriggered;


    @Column(name = "assessed_at")
    private LocalDateTime assessedAt;


    public FraudAssessment() {
    }


    public Long getAssessmentId() {
        return assessmentId;
    }

    public void setAssessmentId(Long assessmentId) {
        this.assessmentId = assessmentId;
    }

    public Claim getClaim() {
        return claim;
    }

    public void setClaim(Claim claim) {
        this.claim = claim;
    }

    public Double getFraudScore() {
        return fraudScore;
    }

    public void setFraudScore(Double fraudScore) {
        this.fraudScore = fraudScore;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }

    public String getRulesTriggered() {
        return rulesTriggered;
    }

    public void setRulesTriggered(String rulesTriggered) {
        this.rulesTriggered = rulesTriggered;
    }

    public LocalDateTime getAssessedAt() {
        return assessedAt;
    }

    public void setAssessedAt(LocalDateTime assessedAt) {
        this.assessedAt = assessedAt;
    }
}