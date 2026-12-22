package com.insureflow.dto;

import java.math.BigDecimal;

public class ClaimDecisionResponse {
	
	private Long claimId;
	private String claimNumber;
	
	private String decision;
	private  String reason;
	
	private boolean policyActive;
	private boolean coverageAvailable;
	private boolean treatmentCovered;
	private boolean amountValid;
	
	private BigDecimal claimAmount;
	private BigDecimal coverageAmount;
	private BigDecimal approvedAmount;
	
	public ClaimDecisionResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public String getClaimNumber() {
		return claimNumber;
	}

	public void setClaimNumber(String claimNumber) {
		this.claimNumber = claimNumber;
	}

	public String getDecision() {
		return decision;
	}

	public void setDecision(String decision) {
		this.decision = decision;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public boolean isPolicyActive() {
		return policyActive;
	}

	public void setPolicyActive(boolean policyActive) {
		this.policyActive = policyActive;
	}

	public boolean isCoverageAvailable() {
		return coverageAvailable;
	}

	public void setCoverageAvailable(boolean coverageAvailable) {
		this.coverageAvailable = coverageAvailable;
	}

	public boolean isTreatmentCovered() {
		return treatmentCovered;
	}

	public void setTreatmentCovered(boolean treatmentCovered) {
		this.treatmentCovered = treatmentCovered;
	}

	public boolean isAmountValid() {
		return amountValid;
	}

	public void setAmountValid(boolean amountValid) {
		this.amountValid = amountValid;
	}

	public BigDecimal getClaimAmount() {
		return claimAmount;
	}

	public void setClaimAmount(BigDecimal claimAmount) {
		this.claimAmount = claimAmount;
	}

	public BigDecimal getCoverageAmount() {
		return coverageAmount;
	}

	public void setCoverageAmount(BigDecimal coverageAmount) {
		this.coverageAmount = coverageAmount;
	}

	public BigDecimal getApprovedAmount() {
		return approvedAmount;
	}

	public void setApprovedAmount(BigDecimal approvedAmount) {
		this.approvedAmount = approvedAmount;
	}
}
