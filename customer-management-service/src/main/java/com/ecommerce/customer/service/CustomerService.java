package com.ecommerce.customer.service;

import com.ecommerce.customer.dto.*;

import java.util.List;

/**
 * Service interface for customer operations.
 * Replaces the monolith's CustomerDelegate and CustomerService.
 */
public interface CustomerService {

    /**
     * Create a new customer.
     */
    CustomerDTO createCustomer(CustomerCreateRequest request);

    /**
     * Get a customer by ID.
     */
    CustomerDTO getCustomerById(Long id);

    /**
     * Get a customer by customer code.
     */
    CustomerDTO getCustomerByCode(String customerCode);

    /**
     * Get all customers.
     */
    List<CustomerDTO> getAllCustomers();

    /**
     * Get customers by type.
     */
    List<CustomerDTO> getCustomersByType(Integer customerTypeId);

    /**
     * Update an existing customer.
     */
    CustomerDTO updateCustomer(Long id, CustomerUpdateRequest request);

    /**
     * Delete a customer.
     */
    void deleteCustomer(Long id);

    /**
     * Search customers by last name.
     */
    List<CustomerDTO> searchByLastName(String lastName);
}