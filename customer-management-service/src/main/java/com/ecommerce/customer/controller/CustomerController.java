package com.ecommerce.customer.controller;

import com.ecommerce.customer.dto.*;
import com.ecommerce.customer.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Customer operations.
 * Replaces the monolith's DisplayCustomerSummaryCommand and related commands.
 *
 * Base URL: /api/v1/customers
 */
@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Customer Management", description = "APIs for managing customer information")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @Operation(summary = "Create a new customer")
    public ResponseEntity<ApiResponse<CustomerDTO>> createCustomer(
            @Valid @RequestBody CustomerCreateRequest request) {
        log.info("REST request to create customer with code: {}", request.getCustomerCode());
        CustomerDTO customer = customerService.createCustomer(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Customer created successfully", customer));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a customer by ID")
    public ResponseEntity<ApiResponse<CustomerDTO>> getCustomerById(
            @Parameter(description = "Customer ID") @PathVariable Long id) {
        log.info("REST request to get customer by ID: {}", id);
        CustomerDTO customer = customerService.getCustomerById(id);
        return ResponseEntity.ok(ApiResponse.success(customer));
    }

    @GetMapping("/code/{customerCode}")
    @Operation(summary = "Get a customer by customer code")
    public ResponseEntity<ApiResponse<CustomerDTO>> getCustomerByCode(
            @Parameter(description = "Customer code") @PathVariable String customerCode) {
        log.info("REST request to get customer by code: {}", customerCode);
        CustomerDTO customer = customerService.getCustomerByCode(customerCode);
        return ResponseEntity.ok(ApiResponse.success(customer));
    }

    @GetMapping
    @Operation(summary = "Get all customers")
    public ResponseEntity<ApiResponse<List<CustomerDTO>>> getAllCustomers() {
        log.info("REST request to get all customers");
        List<CustomerDTO> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(ApiResponse.success(customers));
    }

    @GetMapping("/type/{customerTypeId}")
    @Operation(summary = "Get customers by type")
    public ResponseEntity<ApiResponse<List<CustomerDTO>>> getCustomersByType(
            @Parameter(description = "Customer type ID (1=B2C, 2=B2B, 3=RESELLER, 4=WHOLESALE)")
            @PathVariable Integer customerTypeId) {
        log.info("REST request to get customers by type: {}", customerTypeId);
        List<CustomerDTO> customers = customerService.getCustomersByType(customerTypeId);
        return ResponseEntity.ok(ApiResponse.success(customers));
    }

    @GetMapping("/search")
    @Operation(summary = "Search customers by last name")
    public ResponseEntity<ApiResponse<List<CustomerDTO>>> searchByLastName(
            @Parameter(description = "Last name to search") @RequestParam String lastName) {
        log.info("REST request to search customers by last name: {}", lastName);
        List<CustomerDTO> customers = customerService.searchByLastName(lastName);
        return ResponseEntity.ok(ApiResponse.success(customers));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing customer")
    public ResponseEntity<ApiResponse<CustomerDTO>> updateCustomer(
            @Parameter(description = "Customer ID") @PathVariable Long id,
            @Valid @RequestBody CustomerUpdateRequest request) {
        log.info("REST request to update customer with ID: {}", id);
        CustomerDTO customer = customerService.updateCustomer(id, request);
        return ResponseEntity.ok(ApiResponse.success("Customer updated successfully", customer));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a customer")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(
            @Parameter(description = "Customer ID") @PathVariable Long id) {
        log.info("REST request to delete customer with ID: {}", id);
        customerService.deleteCustomer(id);
        return ResponseEntity.ok(ApiResponse.success("Customer deleted successfully", null));
    }
}