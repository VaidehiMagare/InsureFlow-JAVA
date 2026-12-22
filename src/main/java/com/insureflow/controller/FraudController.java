package com.insureflow.controller;

import com.insureflow.dto.FraudResponse;
import com.insureflow.service.FraudService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fraud")
public class FraudController {

    private final FraudService fraudService;


    public FraudController(
            FraudService fraudService) {

        this.fraudService = fraudService;
    }


    // ASSESS CLAIM
    @PostMapping("/assess/{claimId}")
    public ResponseEntity<FraudResponse> assessClaim(
            @PathVariable Long claimId) {

        FraudResponse response =
                fraudService.assessClaim(claimId);

        return ResponseEntity.ok(response);
    }
}