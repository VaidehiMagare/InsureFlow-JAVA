package com.insureflow.repository;

import com.insureflow.entity.FraudAssessment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FraudAssessmentRepository
        extends JpaRepository<FraudAssessment, Long> {

    Optional<FraudAssessment> findByClaimClaimId(Long claimId);
}