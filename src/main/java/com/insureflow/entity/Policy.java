package com.insureflow.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "policy")
public class Policy {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "policy_id")
	private Long policyId;
	
	@Column(name = "policy_number", nullable = false, unique = true)
	private String policyNumber;
	
	@Column(nullable = false)
	private String plan;
	
	@Column(name = "coverage_amount", nullable = false)
	private BigDecimal coverage_amount;
	
	@Column(name = "premium_amount", nullable = false)
	private BigDecimal premium;
	
	@Column(name = "start_date", nullable = false)
	private LocalDate startDate;
	
	@Column(name = "end_date", nullable=false)
	private LocalDate expiryDate;
	
	@Column(name = "copay_percentage")
	private BigDecimal copayPercentage;
	
	public BigDecimal getCoverage_amount() {
		return coverage_amount;
	}

	public void setCoverage_amount(BigDecimal coverage_amount) {
		this.coverage_amount = coverage_amount;
	}

	public BigDecimal getCopayPercentage() {
		return copayPercentage;
	}

	public void setCopayPercentage(BigDecimal copayPercentage) {
		this.copayPercentage = copayPercentage;
	}

	private BigDecimal deductible;
	
	private String status;
	
	@ManyToOne
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;

	public Policy() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getPolicyId() {
		return policyId;
	}

	public void setPolicyId(Long policyId) {
		this.policyId = policyId;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getPlan() {
		return plan;
	}

	public void setPlan(String plan) {
		this.plan = plan;
	}

	public BigDecimal getCoverageAmount() {
		return coverage_amount;
	}

	public void setCoverageAmount(BigDecimal coverage_amount) {
		this.coverage_amount = coverage_amount;
	}

	public BigDecimal getPremium() {
		return premium;
	}

	public void setPremium(BigDecimal premium) {
		this.premium = premium;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

	public BigDecimal getDeductible() {
		return deductible;
	}

	public void setDeductible(BigDecimal deductible) {
		this.deductible = deductible;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
}
