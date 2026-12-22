package com.insureflow.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "settlement")
public class Settlement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "settlement_id")
    private Long settlementId;


    @OneToOne
    @JoinColumn(name = "claim_id", nullable = false, unique = true)
    private Claim claim;


    @Column(name = "approved_amount")
    private BigDecimal approvedAmount;


    @Column(name = "deductible")
    private BigDecimal deductible;


    @Column(name = "non_covered_amount")
    private BigDecimal nonCoveredAmount;


    @Column(name = "copay_amount")
    private BigDecimal copayAmount;


    @Column(name = "final_settlement_amount")
    private BigDecimal finalSettlementAmount;


    @Column(name = "settlement_date")
    private LocalDate settlementDate;


    @Column(name = "payment_status")
    private String paymentStatus;


    @Column(name = "payment_reference")
    private String paymentReference;


    private String remarks;


    @Column(name = "created_at")
    private LocalDateTime createdAt;


    public Settlement() {
    }


    public Long getSettlementId() {
        return settlementId;
    }

    public void setSettlementId(Long settlementId) {
        this.settlementId = settlementId;
    }


    public Claim getClaim() {
        return claim;
    }

    public void setClaim(Claim claim) {
        this.claim = claim;
    }


    public BigDecimal getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(BigDecimal approvedAmount) {
        this.approvedAmount = approvedAmount;
    }


    public BigDecimal getDeductible() {
        return deductible;
    }

    public void setDeductible(BigDecimal deductible) {
        this.deductible = deductible;
    }


    public BigDecimal getNonCoveredAmount() {
        return nonCoveredAmount;
    }

    public void setNonCoveredAmount(BigDecimal nonCoveredAmount) {
        this.nonCoveredAmount = nonCoveredAmount;
    }


    public BigDecimal getCopayAmount() {
        return copayAmount;
    }

    public void setCopayAmount(BigDecimal copayAmount) {
        this.copayAmount = copayAmount;
    }


    public BigDecimal getFinalSettlementAmount() {
        return finalSettlementAmount;
    }

    public void setFinalSettlementAmount(
            BigDecimal finalSettlementAmount) {

        this.finalSettlementAmount =
                finalSettlementAmount;
    }


    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }


    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }


    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }


    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}