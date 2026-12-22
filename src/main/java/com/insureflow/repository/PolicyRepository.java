package com.insureflow.repository;

import com.insureflow.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository extends JpaRepository<Policy, Long>{

}

//This repository is going to work with the Policy entity.
//The ID of the Policy entity is of type Long