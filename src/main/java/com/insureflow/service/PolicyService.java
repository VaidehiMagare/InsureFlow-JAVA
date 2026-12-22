package com.insureflow.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.insureflow.entity.Policy;
import com.insureflow.dto.PolicyRequest;
import com.insureflow.dto.PolicyResponse;
import com.insureflow.entity.Customer;
import com.insureflow.repository.CustomerRepository;
import com.insureflow.repository.PolicyRepository;

@Service
public class PolicyService {
	
	private final PolicyRepository policyRepository;
	private final CustomerRepository customerRepository;
	
	public PolicyService(
			PolicyRepository policyRepository,
			CustomerRepository customerRepository) {
		this.policyRepository = policyRepository;
		this.customerRepository = customerRepository;
	}
	
	public List<PolicyResponse> getAllPolicies() {
	    return policyRepository.findAll()
	            .stream()
	            .map(this::convertToResponse)
	            .toList();
	}
	
	//CREATE POLICY
	public PolicyResponse createPolicy(PolicyRequest request) {
		
		Customer customer = customerRepository
				.findById(request.getCustomerId())
				.orElseThrow(() ->
					new RuntimeException(
							"Customer not found with ID: "
							+ request.getCustomerId()));
		
		Policy policy = new Policy();
		
		policy.setPolicyNumber(request.getPolicyNumber());
		policy.setPlan(request.getPlan());
		policy.setCoverageAmount(request.getCoverageAmount());
		policy.setPremium(request.getPremium());
		policy.setStartDate(request.getStartDate());
		policy.setExpiryDate(request.getExpiryDate());
		policy.setDeductible(request.getDeductible());
		policy.setStatus(request.getStatus());
		policy.setCustomer(customer);
		
		Policy savedPolicy = policyRepository.save(policy);
		
		return convertToResponse(savedPolicy);
	}
	
	// UPDATE POLICY
    public PolicyResponse updatePolicy(
            Long id,
            PolicyRequest request) {

        Policy policy = policyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Policy not found with ID: " + id));

        Customer customer = customerRepository
                .findById(request.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found with ID: "
                                        + request.getCustomerId()));

        policy.setPolicyNumber(request.getPolicyNumber());
        policy.setPlan(request.getPlan());
        policy.setCoverageAmount(request.getCoverageAmount());
        policy.setPremium(request.getPremium());
        policy.setStartDate(request.getStartDate());
        policy.setExpiryDate(request.getExpiryDate());
        policy.setDeductible(request.getDeductible());
        policy.setStatus(request.getStatus());
        policy.setCustomer(customer);

        Policy updatedPolicy = policyRepository.save(policy);

        return convertToResponse(updatedPolicy);
    }
    
    // DELETE POLICY
    public void deletePolicy(Long id) {

        if (!policyRepository.existsById(id)) {

            throw new RuntimeException(
                    "Policy not found with ID: " + id);
        }

        policyRepository.deleteById(id);
    }
    
    // ENTITY → RESPONSE
    private PolicyResponse convertToResponse(Policy policy) {

        PolicyResponse response = new PolicyResponse();

        response.setPolicyId(policy.getPolicyId());

        response.setCustomerId(
                policy.getCustomer().getCustomerId());

        response.setPolicyNumber(
                policy.getPolicyNumber());

        response.setPlan(
                policy.getPlan());

        response.setCoverageAmount(
                policy.getCoverageAmount());

        response.setPremium(
                policy.getPremium());

        response.setStartDate(
                policy.getStartDate());

        response.setExpiryDate(
                policy.getExpiryDate());

        response.setDeductible(
                policy.getDeductible());

        response.setStatus(
                policy.getStatus());

        return response;
    }
}
