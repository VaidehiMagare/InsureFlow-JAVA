package com.insureflow.controller;

import com.insureflow.entity.Settlement;
import com.insureflow.service.SettlementService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settlements")
public class SettlementController {

    private final SettlementService settlementService;


    public SettlementController(
            SettlementService settlementService) {

        this.settlementService =
                settlementService;
    }


    @PostMapping("/{claimId}")
    public ResponseEntity<Settlement> calculateSettlement(
            @PathVariable Long claimId) {

        Settlement settlement =
                settlementService
                        .calculateSettlement(claimId);

        return ResponseEntity.ok(settlement);
    }
}