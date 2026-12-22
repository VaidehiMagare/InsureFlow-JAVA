package com.insureflow.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.insureflow.dto.PolicyRequest;
import com.insureflow.dto.PolicyResponse;
import com.insureflow.service.PolicyService;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {
	private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }
    
    // POST /api/policies
    @PostMapping
    public ResponseEntity<PolicyResponse> createPolicy(
            @RequestBody PolicyRequest request) {

        PolicyResponse response =
                policyService.createPolicy(request);

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED
        );
    }
    
    // GET /api/policies
    @GetMapping
    public ResponseEntity<List<PolicyResponse>> getAllPolicies() {

        return ResponseEntity.ok(
                policyService.getAllPolicies()
        );
    }
    
    // PUT /api/policies/{id}
    @PutMapping("/{id}")
    public ResponseEntity<PolicyResponse> updatePolicy(
            @PathVariable Long id,
            @RequestBody PolicyRequest request) {

        return ResponseEntity.ok(
                policyService.updatePolicy(id, request)
        );
    }
    
    // DELETE /api/policies/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePolicy(
            @PathVariable Long id) {

        policyService.deletePolicy(id);

        return ResponseEntity.noContent().build();
    }
}
