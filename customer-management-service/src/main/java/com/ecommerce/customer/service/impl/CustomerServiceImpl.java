package com.ecommerce.customer.service.impl;

import com.ecommerce.customer.dto.*;
import com.ecommerce.customer.entity.Customer;
import com.ecommerce.customer.entity.CustomerAddress;
import com.ecommerce.customer.entity.enums.AddressType;
import com.ecommerce.customer.entity.enums.CustomerType;
import com.ecommerce.customer.exception.DuplicateResourceException;
import com.ecommerce.customer.exception.ResourceNotFoundException;
import com.ecommerce.customer.repository.CustomerRepository;
import com.ecommerce.customer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of CustomerService.
 * Replaces the monolith's CustomerDelegate with proper Spring patterns.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    @Transactional
    public CustomerDTO createCustomer(CustomerCreateRequest request) {
        log.info("Creating customer with code: {}", request.getCustomerCode());

        // Check for duplicate email
        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Customer", "email", request.getEmail());
        }

        // Check for duplicate customer code
        if (customerRepository.existsByCustomerCode(request.getCustomerCode())) {
            throw new DuplicateResourceException("Customer", "customerCode", request.getCustomerCode());
        }

        // Validate customer type
        CustomerType.fromId(request.getCustomerTypeId());

        Customer customer = mapToEntity(request);

        // Add addresses if provided
        if (request.getAddresses() != null) {
            for (AddressCreateRequest addrReq : request.getAddresses()) {
                CustomerAddress address = mapToAddressEntity(addrReq);
                customer.addAddress(address);
            }
        }

        Customer savedCustomer = customerRepository.save(customer);
        log.info("Customer created successfully with ID: {}", savedCustomer.getId());

        return mapToDTO(savedCustomer);
    }

    @Override
    public CustomerDTO getCustomerById(Long id) {
        log.info("Fetching customer with ID: {}", id);
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
        return mapToDTO(customer);
    }

    @Override
    public CustomerDTO getCustomerByCode(String customerCode) {
        log.info("Fetching customer with code: {}", customerCode);
        Customer customer = customerRepository.findByCustomerCode(customerCode)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "customerCode", customerCode));
        return mapToDTO(customer);
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        log.info("Fetching all customers");
        return customerRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<CustomerDTO> getCustomersByType(Integer customerTypeId) {
        log.info("Fetching customers by type ID: {}", customerTypeId);
        CustomerType.fromId(customerTypeId); // Validate type exists
        return customerRepository.findByCustomerTypeId(customerTypeId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CustomerDTO updateCustomer(Long id, CustomerUpdateRequest request) {
        log.info("Updating customer with ID: {}", id);

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));

        // Check email uniqueness if changed
        if (request.getEmail() != null && !request.getEmail().equals(customer.getEmail())) {
            if (customerRepository.existsByEmail(request.getEmail())) {
                throw new DuplicateResourceException("Customer", "email", request.getEmail());
            }
            customer.setEmail(request.getEmail());
        }

        if (request.getFirstName() != null) customer.setFirstName(request.getFirstName());
        if (request.getLastName() != null) customer.setLastName(request.getLastName());
        if (request.getDateOfBirth() != null) customer.setDateOfBirth(request.getDateOfBirth());
        if (request.getPreferredLanguage() != null) customer.setPreferredLanguage(request.getPreferredLanguage());
        if (request.getSpecialAssistance() != null) customer.setSpecialAssistance(request.getSpecialAssistance());
        if (request.getTestCustomer() != null) customer.setTestCustomer(request.getTestCustomer());
        if (request.getCustomerTypeId() != null) {
            CustomerType.fromId(request.getCustomerTypeId()); // Validate
            customer.setCustomerTypeId(request.getCustomerTypeId());
        }
        if (request.getLoyaltyLevel() != null) customer.setLoyaltyLevel(request.getLoyaltyLevel());
        if (request.getMarketingOptIn() != null) customer.setMarketingOptIn(request.getMarketingOptIn());
        if (request.getDayPhone() != null) customer.setDayPhone(request.getDayPhone());
        if (request.getEveningPhone() != null) customer.setEveningPhone(request.getEveningPhone());
        if (request.getMobilePhone() != null) customer.setMobilePhone(request.getMobilePhone());
        if (request.getProspect() != null) customer.setProspect(request.getProspect());
        if (request.getRecommendationEngineUrl() != null) customer.setRecommendationEngineUrl(request.getRecommendationEngineUrl());

        Customer updatedCustomer = customerRepository.save(customer);
        log.info("Customer updated successfully with ID: {}", updatedCustomer.getId());

        return mapToDTO(updatedCustomer);
    }

    @Override
    @Transactional
    public void deleteCustomer(Long id) {
        log.info("Deleting customer with ID: {}", id);
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
        customerRepository.delete(customer);
        log.info("Customer deleted successfully with ID: {}", id);
    }

    @Override
    public List<CustomerDTO> searchByLastName(String lastName) {
        log.info("Searching customers by last name: {}", lastName);
        return customerRepository.findByLastNameContainingIgnoreCase(lastName).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ==================== Mapping Methods ====================

    private Customer mapToEntity(CustomerCreateRequest request) {
        return Customer.builder()
                .customerCode(request.getCustomerCode())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .dateOfBirth(request.getDateOfBirth())
                .joinedDate(request.getJoinedDate())
                .preferredLanguage(request.getPreferredLanguage() != null ? request.getPreferredLanguage() : "English")
                .specialAssistance(request.getSpecialAssistance() != null ? request.getSpecialAssistance() : false)
                .testCustomer(request.getTestCustomer() != null ? request.getTestCustomer() : false)
                .customerTypeId(request.getCustomerTypeId())
                .loyaltyLevel(request.getLoyaltyLevel() != null ? request.getLoyaltyLevel() : "Standard")
                .marketingOptIn(request.getMarketingOptIn() != null ? request.getMarketingOptIn() : false)
                .dayPhone(request.getDayPhone())
                .eveningPhone(request.getEveningPhone())
                .mobilePhone(request.getMobilePhone())
                .prospect(request.getProspect() != null ? request.getProspect() : false)
                .recommendationEngineUrl(request.getRecommendationEngineUrl())
                .build();
    }

    private CustomerAddress mapToAddressEntity(AddressCreateRequest request) {
        return CustomerAddress.builder()
                .addressType(AddressType.valueOf(request.getAddressType().toUpperCase()))
                .streetAddress(request.getStreetAddress())
                .city(request.getCity())
                .state(request.getState())
                .zipCode(request.getZipCode())
                .country(request.getCountry() != null ? request.getCountry() : "US")
                .isDefault(request.getIsDefault() != null ? request.getIsDefault() : false)
                .build();
    }

    private CustomerDTO mapToDTO(Customer customer) {
        CustomerType type = customer.getCustomerType();
        return CustomerDTO.builder()
                .id(customer.getId())
                .customerCode(customer.getCustomerCode())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .dateOfBirth(customer.getDateOfBirth())
                .joinedDate(customer.getJoinedDate())
                .preferredLanguage(customer.getPreferredLanguage())
                .specialAssistance(customer.getSpecialAssistance())
                .testCustomer(customer.getTestCustomer())
                .customerType(type.getCode())
                .customerTypeDescription(type.getDescription())
                .loyaltyLevel(customer.getLoyaltyLevel())
                .marketingOptIn(customer.getMarketingOptIn())
                .dayPhone(customer.getDayPhone())
                .eveningPhone(customer.getEveningPhone())
                .mobilePhone(customer.getMobilePhone())
                .prospect(customer.getProspect())
                .recommendationEngineUrl(customer.getRecommendationEngineUrl())
                .addresses(customer.getAddresses() != null ?
                        customer.getAddresses().stream().map(this::mapToAddressDTO).collect(Collectors.toList()) : null)
                .createdAt(customer.getCreatedAt())
                .updatedAt(customer.getUpdatedAt())
                .build();
    }

    private AddressDTO mapToAddressDTO(CustomerAddress address) {
        return AddressDTO.builder()
                .id(address.getId())
                .addressType(address.getAddressType().name())
                .streetAddress(address.getStreetAddress())
                .city(address.getCity())
                .state(address.getState())
                .zipCode(address.getZipCode())
                .country(address.getCountry())
                .isDefault(address.getIsDefault())
                .build();
    }
}