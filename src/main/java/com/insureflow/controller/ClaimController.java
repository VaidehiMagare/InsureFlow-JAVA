package com.insureflow.controller;

import com.insureflow.dto.ClaimDecisionResponse;
import com.insureflow.dto.ClaimRequest;
import com.insureflow.dto.ClaimResponse;
import com.insureflow.service.ClaimDecisionService;
import com.insureflow.service.ClaimService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {

    private final ClaimService claimService;
    private final ClaimDecisionService claimDecisionService;


    public ClaimController(
            ClaimService claimService,
            ClaimDecisionService claimDecisionService) {

        this.claimService = claimService;
        this.claimDecisionService =
                claimDecisionService;
    }


    // CREATE CLAIM
    @PostMapping
    public ResponseEntity<ClaimResponse> createClaim(
            @RequestBody ClaimRequest request) {

        ClaimResponse response =
                claimService.createClaim(request);

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED
        );
    }


    // GET ALL CLAIMS
    @GetMapping
    public ResponseEntity<List<ClaimResponse>> getAllClaims() {

        return ResponseEntity.ok(
                claimService.getAllClaims()
        );
    }


    // GET CLAIM BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ClaimResponse> getClaimById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                claimService.getClaimById(id)
        );
    }


    // UPDATE CLAIM STATUS
    @PutMapping("/{id}/status")
    public ResponseEntity<ClaimResponse> updateClaimStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        String status = request.get("status");

        return ResponseEntity.ok(
                claimService.updateClaimStatus(
                        id,
                        status
                )
        );
    }


    // CLAIM DECISION ENGINE
    @PostMapping("/{id}/decision")
    public ResponseEntity<ClaimDecisionResponse> evaluateClaim(
            @PathVariable Long id) {

        ClaimDecisionResponse response =
                claimDecisionService.evaluateClaim(id);

        return ResponseEntity.ok(response);
    }
}