package com.ecommerce.customer.controller;

import com.ecommerce.customer.dto.*;
import com.ecommerce.customer.service.OrderHistoryService;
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
 * REST Controller for Order History operations.
 * Replaces the monolith's CustomerOrderHistoryAddCommand and related commands.
 *
 * Base URL: /api/v1/customers/{customerId}/order-history
 */
@RestController
@RequestMapping("/api/v1/customers/{customerId}/order-history")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Order History Management", description = "APIs for managing customer order history")
public class OrderHistoryController {

    private final OrderHistoryService orderHistoryService;

    @PostMapping
    @Operation(summary = "Add an order history entry for a customer")
    public ResponseEntity<ApiResponse<OrderHistoryDTO>> addOrderHistory(
            @Parameter(description = "Customer ID") @PathVariable Long customerId,
            @Valid @RequestBody OrderHistoryCreateRequest request) {
        log.info("REST request to add order history for customer ID: {}", customerId);
        OrderHistoryDTO orderHistory = orderHistoryService.addOrderHistory(customerId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order history entry created successfully", orderHistory));
    }

    @GetMapping
    @Operation(summary = "Get all order history entries for a customer")
    public ResponseEntity<ApiResponse<List<OrderHistoryDTO>>> getOrderHistory(
            @Parameter(description = "Customer ID") @PathVariable Long customerId,
            @Parameter(description = "Filter by external flag") @RequestParam(required = false) Boolean includeExternal) {
        log.info("REST request to get order history for customer ID: {}, includeExternal: {}", customerId, includeExternal);
        List<OrderHistoryDTO> history = orderHistoryService.getOrderHistoryByCustomerId(customerId, includeExternal);
        return ResponseEntity.ok(ApiResponse.success(history));
    }

    @GetMapping("/{orderHistoryId}")
    @Operation(summary = "Get a specific order history entry")
    public ResponseEntity<ApiResponse<OrderHistoryDTO>> getOrderHistoryById(
            @Parameter(description = "Customer ID") @PathVariable Long customerId,
            @Parameter(description = "Order History ID") @PathVariable Long orderHistoryId) {
        log.info("REST request to get order history ID: {} for customer ID: {}", orderHistoryId, customerId);
        OrderHistoryDTO orderHistory = orderHistoryService.getOrderHistoryById(customerId, orderHistoryId);
        return ResponseEntity.ok(ApiResponse.success(orderHistory));
    }

    @PutMapping("/{orderHistoryId}")
    @Operation(summary = "Update an order history entry")
    public ResponseEntity<ApiResponse<OrderHistoryDTO>> updateOrderHistory(
            @Parameter(description = "Customer ID") @PathVariable Long customerId,
            @Parameter(description = "Order History ID") @PathVariable Long orderHistoryId,
            @Valid @RequestBody OrderHistoryCreateRequest request) {
        log.info("REST request to update order history ID: {} for customer ID: {}", orderHistoryId, customerId);
        OrderHistoryDTO orderHistory = orderHistoryService.updateOrderHistory(customerId, orderHistoryId, request);
        return ResponseEntity.ok(ApiResponse.success("Order history entry updated successfully", orderHistory));
    }

    @DeleteMapping("/{orderHistoryId}")
    @Operation(summary = "Delete an order history entry")
    public ResponseEntity<ApiResponse<Void>> deleteOrderHistory(
            @Parameter(description = "Customer ID") @PathVariable Long customerId,
            @Parameter(description = "Order History ID") @PathVariable Long orderHistoryId) {
        log.info("REST request to delete order history ID: {} for customer ID: {}", orderHistoryId, customerId);
        orderHistoryService.deleteOrderHistory(customerId, orderHistoryId);
        return ResponseEntity.ok(ApiResponse.success("Order history entry deleted successfully", null));
    }
}