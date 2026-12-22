package com.insureflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insureflow.entity.Claim;

public interface ClaimRepository extends JpaRepository<Claim, Long> {

}
