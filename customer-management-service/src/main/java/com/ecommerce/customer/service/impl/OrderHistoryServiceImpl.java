package com.ecommerce.customer.service.impl;

import com.ecommerce.customer.dto.OrderHistoryCreateRequest;
import com.ecommerce.customer.dto.OrderHistoryDTO;
import com.ecommerce.customer.entity.Customer;
import com.ecommerce.customer.entity.OrderHistory;
import com.ecommerce.customer.exception.ResourceNotFoundException;
import com.ecommerce.customer.repository.CustomerRepository;
import com.ecommerce.customer.repository.OrderHistoryRepository;
import com.ecommerce.customer.service.OrderHistoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of OrderHistoryService.
 * Replaces the monolith's OrderHistoryDelegate with proper Spring patterns.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class OrderHistoryServiceImpl implements OrderHistoryService {

    private final CustomerRepository customerRepository;
    private final OrderHistoryRepository orderHistoryRepository;

    @Override
    @Transactional
    public OrderHistoryDTO addOrderHistory(Long customerId, OrderHistoryCreateRequest request) {
        log.info("Adding order history for customer ID: {}, order number: {}", customerId, request.getOrderNumber());

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", customerId));

        OrderHistory orderHistory = mapToEntity(request, customer);
        OrderHistory savedEntry = orderHistoryRepository.save(orderHistory);

        log.info("Order history entry created with ID: {} for customer ID: {}", savedEntry.getId(), customerId);
        return mapToDTO(savedEntry);
    }

    @Override
    public List<OrderHistoryDTO> getOrderHistoryByCustomerId(Long customerId) {
        log.info("Fetching order history for customer ID: {}", customerId);
        validateCustomerExists(customerId);
        return orderHistoryRepository.findByCustomerIdOrderByOrderDateDesc(customerId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderHistoryDTO> getOrderHistoryByCustomerId(Long customerId, Boolean includeExternal) {
        log.info("Fetching order history for customer ID: {}, includeExternal: {}", customerId, includeExternal);
        validateCustomerExists(customerId);

        if (includeExternal == null) {
            return getOrderHistoryByCustomerId(customerId);
        }

        return orderHistoryRepository.findByCustomerIdAndIsExternalOrderByOrderDateDesc(customerId, includeExternal)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrderHistoryDTO getOrderHistoryById(Long customerId, Long orderHistoryId) {
        log.info("Fetching order history ID: {} for customer ID: {}", orderHistoryId, customerId);
        validateCustomerExists(customerId);

        OrderHistory orderHistory = orderHistoryRepository.findById(orderHistoryId)
                .orElseThrow(() -> new ResourceNotFoundException("OrderHistory", "id", orderHistoryId));

        if (!orderHistory.getCustomer().getId().equals(customerId)) {
            throw new ResourceNotFoundException("OrderHistory", "id", orderHistoryId);
        }

        return mapToDTO(orderHistory);
    }

    @Override
    @Transactional
    public OrderHistoryDTO updateOrderHistory(Long customerId, Long orderHistoryId, OrderHistoryCreateRequest request) {
        log.info("Updating order history ID: {} for customer ID: {}", orderHistoryId, customerId);
        validateCustomerExists(customerId);

        OrderHistory orderHistory = orderHistoryRepository.findById(orderHistoryId)
                .orElseThrow(() -> new ResourceNotFoundException("OrderHistory", "id", orderHistoryId));

        if (!orderHistory.getCustomer().getId().equals(customerId)) {
            throw new ResourceNotFoundException("OrderHistory", "id", orderHistoryId);
        }

        orderHistory.setOrderNumber(request.getOrderNumber());
        orderHistory.setOrderTypeId(request.getOrderTypeId());
        orderHistory.setOrderDate(request.getOrderDate());
        orderHistory.setRepresentative(request.getRepresentative());
        orderHistory.setNote(request.getNote());
        if (request.getRecordType() != null) orderHistory.setRecordType(request.getRecordType());
        if (request.getIsExternal() != null) orderHistory.setIsExternal(request.getIsExternal());
        if (request.getCreateWorkQueue() != null) orderHistory.setWorkQueueCreated(request.getCreateWorkQueue());
        if (request.getWorkQueueTypeId() != null) orderHistory.setWorkQueueTypeId(request.getWorkQueueTypeId());
        if (request.getWorkQueueReason() != null) orderHistory.setWorkQueueReason(request.getWorkQueueReason());
        if (request.getWorkQueueDueDate() != null) orderHistory.setWorkQueueDueDate(request.getWorkQueueDueDate());
        if (request.getWorkQueueNotes() != null) orderHistory.setWorkQueueNotes(request.getWorkQueueNotes());

        OrderHistory updatedEntry = orderHistoryRepository.save(orderHistory);
        log.info("Order history entry updated with ID: {}", updatedEntry.getId());

        return mapToDTO(updatedEntry);
    }

    @Override
    @Transactional
    public void deleteOrderHistory(Long customerId, Long orderHistoryId) {
        log.info("Deleting order history ID: {} for customer ID: {}", orderHistoryId, customerId);
        validateCustomerExists(customerId);

        OrderHistory orderHistory = orderHistoryRepository.findById(orderHistoryId)
                .orElseThrow(() -> new ResourceNotFoundException("OrderHistory", "id", orderHistoryId));

        if (!orderHistory.getCustomer().getId().equals(customerId)) {
            throw new ResourceNotFoundException("OrderHistory", "id", orderHistoryId);
        }

        orderHistoryRepository.delete(orderHistory);
        log.info("Order history entry deleted with ID: {}", orderHistoryId);
    }

    // ==================== Helper Methods ====================

    private void validateCustomerExists(Long customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer", "id", customerId);
        }
    }

    private OrderHistory mapToEntity(OrderHistoryCreateRequest request, Customer customer) {
        return OrderHistory.builder()
                .customer(customer)
                .orderNumber(request.getOrderNumber())
                .orderTypeId(request.getOrderTypeId())
                .orderDate(request.getOrderDate())
                .representative(request.getRepresentative())
                .note(request.getNote())
                .recordType(request.getRecordType() != null ? request.getRecordType() : "INTERNAL")
                .isExternal(request.getIsExternal() != null ? request.getIsExternal() : false)
                .workQueueCreated(request.getCreateWorkQueue() != null ? request.getCreateWorkQueue() : false)
                .workQueueTypeId(request.getWorkQueueTypeId())
                .workQueueReason(request.getWorkQueueReason())
                .workQueueDueDate(request.getWorkQueueDueDate())
                .workQueueNotes(request.getWorkQueueNotes())
                .build();
    }

    private OrderHistoryDTO mapToDTO(OrderHistory orderHistory) {
        return OrderHistoryDTO.builder()
                .id(orderHistory.getId())
                .customerId(orderHistory.getCustomer().getId())
                .orderNumber(orderHistory.getOrderNumber())
                .orderTypeId(orderHistory.getOrderTypeId())
                .orderDate(orderHistory.getOrderDate())
                .representative(orderHistory.getRepresentative())
                .note(orderHistory.getNote())
                .recordType(orderHistory.getRecordType())
                .isExternal(orderHistory.getIsExternal())
                .workQueueCreated(orderHistory.getWorkQueueCreated())
                .workQueueTypeId(orderHistory.getWorkQueueTypeId())
                .workQueueReason(orderHistory.getWorkQueueReason())
                .workQueueDueDate(orderHistory.getWorkQueueDueDate())
                .workQueueNotes(orderHistory.getWorkQueueNotes())
                .createdAt(orderHistory.getCreatedAt())
                .updatedAt(orderHistory.getUpdatedAt())
                .build();
    }
}