package com.insureflow.service;

import com.insureflow.dto.CustomerRequest;
import com.insureflow.dto.CustomerResponse;
import com.insureflow.entity.Customer;
import com.insureflow.repository.CustomerRepository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CustomerService {
	
	private final CustomerRepository customerRepository;
	
	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}
	
	public CustomerResponse createCustomer(CustomerRequest request) {
		Customer customer = new Customer();
		
		customer.setFirstName(request.getFirstName());
		customer.setLastName(request.getLastName());
		customer.setEmail(request.getEmail());
		customer.setPhone(request.getPhone());
		customer.setDateOfBirth(request.getDateOfBirth());
		customer.setAddress(request.getAddress());
		customer.setCreatedAt(LocalDateTime.now());
		
		Customer savedCustomer = customerRepository.save(customer);
		
		return convertToResponse(savedCustomer);
	}
	
	public List<CustomerResponse> getAllCustomer() {
		return customerRepository.findAll()
				.stream()
				.map(this::convertToResponse)
				.toList();
	}
	
	public CustomerResponse getCustomerById(Long id) {
		Customer customer = customerRepository.findById(id)
		.orElseThrow(() ->
		new RuntimeException("Customer not found with  ID: " + id));
		
		return convertToResponse(customer);
	}
	
	public CustomerResponse updateCustomer(Long id, CustomerRequest request) {
		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> 
				new  RuntimeException("Customer not found with ID " + id));
		
		customer.setFirstName(request.getFirstName());
		customer.setLastName(request.getLastName());
		customer.setEmail(request.getEmail());
		customer.setPhone(request.getPhone());
		customer.setDateOfBirth(request.getDateOfBirth());
		customer.setAddress(request.getAddress());
		
		Customer updatedCustomer = customerRepository.save(customer);
		
		return convertToResponse(updatedCustomer);
	}
	
	public void deleteCustomer(Long id) {
		if (!customerRepository.existsById(id)) {
			throw new RuntimeException(
					"Customer not found with ID: " + id);
		}
		customerRepository.deleteById(id);
	}
	
	private CustomerResponse convertToResponse(Customer customer) {
		CustomerResponse response = new CustomerResponse();
		
		response.setCustomerId(customer.getCustomerId());
		response.setFirstName(customer.getFirstName());
		response.setLastName(customer.getLastName());
		response.setEmail(customer.getEmail());
		response.setPhone(customer.getPhone());
		response.setDateOfBirth(customer.getDateOfBirth());
		response.setAddress(customer.getAddress());
		response.setCreatedAt(customer.getCreatedAt());
		
		return response;
	}
}
