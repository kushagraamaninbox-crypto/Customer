package com.ecommerce.customer.service;

import com.ecommerce.customer.dto.OrderHistoryCreateRequest;
import com.ecommerce.customer.dto.OrderHistoryDTO;

import java.util.List;

/**
 * Service interface for order history operations.
 * Replaces the monolith's OrderHistoryDelegate.
 */
public interface OrderHistoryService {

    /**
     * Add an order history entry for a customer.
     */
    OrderHistoryDTO addOrderHistory(Long customerId, OrderHistoryCreateRequest request);

    /**
     * Get all order history entries for a customer.
     */
    List<OrderHistoryDTO> getOrderHistoryByCustomerId(Long customerId);

    /**
     * Get all order history entries for a customer, optionally filtering by external flag.
     */
    List<OrderHistoryDTO> getOrderHistoryByCustomerId(Long customerId, Boolean includeExternal);

    /**
     * Get a specific order history entry.
     */
    OrderHistoryDTO getOrderHistoryById(Long customerId, Long orderHistoryId);

    /**
     * Update an order history entry.
     */
    OrderHistoryDTO updateOrderHistory(Long customerId, Long orderHistoryId, OrderHistoryCreateRequest request);

    /**
     * Delete an order history entry.
     */
    void deleteOrderHistory(Long customerId, Long orderHistoryId);
}