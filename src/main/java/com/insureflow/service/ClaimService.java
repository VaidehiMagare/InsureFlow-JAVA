package com.insureflow.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.insureflow.dto.ClaimRequest;
import com.insureflow.dto.ClaimResponse;
import com.insureflow.entity.Claim;
import com.insureflow.entity.Customer;
import com.insureflow.entity.Hospital;
import com.insureflow.entity.Policy;
import com.insureflow.repository.ClaimRepository;
import com.insureflow.repository.CustomerRepository;
import com.insureflow.repository.HospitalRepository;
import com.insureflow.repository.PolicyRepository;

@Service
public class ClaimService {
	
	private final ClaimRepository claimRepository;
	private final CustomerRepository customerRepository;
	private final PolicyRepository policyRepository;
	private final HospitalRepository hospitalRepository;
	

	public ClaimService(ClaimRepository claimRepository, CustomerRepository customerRepository,
			PolicyRepository policyRepository, HospitalRepository hospitalRepository) {
		super();
		this.claimRepository = claimRepository;
		this.customerRepository = customerRepository;
		this.policyRepository = policyRepository;
		this.hospitalRepository = hospitalRepository;
	}
	
	// CREATE CLAIM
	public ClaimResponse createClaim(ClaimRequest request) {
		
		Customer customer = customerRepository
                .findById(request.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found with ID: "
                                        + request.getCustomerId()));
		
		Policy policy = policyRepository
                .findById(request.getPolicyId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Policy not found with ID: "
                                        + request.getPolicyId()));
		
		Hospital hospital = null;

        if (request.getHospitalId() != null) {

            hospital = hospitalRepository
                    .findById(request.getHospitalId())
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Hospital not found with ID: "
                                            + request.getHospitalId()));
	}
        Claim claim = new Claim();

        claim.setClaimNumber(request.getClaimNumber());

        claim.setCustomer(customer);
        claim.setPolicy(policy);
        claim.setHospital(hospital);

        claim.setDiagnosis(request.getDiagnosis());
        claim.setTreatment(request.getTreatment());
        claim.setClaimAmount(request.getClaimAmount());

        claim.setClaimDate(request.getClaimDate());
        claim.setTreatmentDate(request.getTreatmentDate());

        claim.setStatus("SUBMITTED");

        claim.setCreatedAt(LocalDateTime.now());


        Claim savedClaim = claimRepository.save(claim);

        return convertToResponse(savedClaim);
	}
	
	// GET ALL CLAIMS
    public List<ClaimResponse> getAllClaims() {

        return claimRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    
 // GET CLAIM BY ID
    public ClaimResponse getClaimById(Long id) {

        Claim claim = claimRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Claim not found with ID: " + id));

        return convertToResponse(claim);
    }
    
 // UPDATE CLAIM STATUS
    public ClaimResponse updateClaimStatus(
            Long id,
            String status) {

        Claim claim = claimRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Claim not found with ID: " + id));

        claim.setStatus(status);

        Claim updatedClaim = claimRepository.save(claim);

        return convertToResponse(updatedClaim);
    }
    
 // ENTITY → RESPONSE
    private ClaimResponse convertToResponse(Claim claim) {

        ClaimResponse response = new ClaimResponse();

        response.setClaimId(
                claim.getClaimId());

        response.setClaimNumber(
                claim.getClaimNumber());

        response.setCustomerId(
                claim.getCustomer().getCustomerId());

        response.setPolicyId(
                claim.getPolicy().getPolicyId());

        if (claim.getHospital() != null) {

            response.setHospitalId(
                    claim.getHospital().getHospitalId());
        }

        response.setDiagnosis(
                claim.getDiagnosis());

        response.setTreatment(
                claim.getTreatment());

        response.setClaimAmount(
                claim.getClaimAmount());

        response.setStatus(
                claim.getStatus());

        response.setClaimDate(
                claim.getClaimDate());

        response.setTreatmentDate(
                claim.getTreatmentDate());

        response.setCreatedAt(
                claim.getCreatedAt());

        return response;
    }
}
