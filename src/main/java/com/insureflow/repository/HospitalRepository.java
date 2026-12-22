package com.insureflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insureflow.entity.Hospital;

public interface HospitalRepository extends JpaRepository<Hospital, Long>{

}
