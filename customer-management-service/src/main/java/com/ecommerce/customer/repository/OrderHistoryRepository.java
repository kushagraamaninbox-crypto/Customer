package com.ecommerce.customer.repository;

import com.ecommerce.customer.entity.OrderHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA Repository for OrderHistory entity.
 * Replaces the monolith's OrderHistoryDAO.
 */
@Repository
public interface OrderHistoryRepository extends JpaRepository<OrderHistory, Long> {

    /**
     * Find all order history entries for a customer.
     */
    List<OrderHistory> findByCustomerIdOrderByOrderDateDesc(Long customerId);

    /**
     * Find order history by order number.
     */
    Optional<OrderHistory> findByOrderNumber(String orderNumber);

    /**
     * Find order history entries by customer ID and external flag.
     */
    List<OrderHistory> findByCustomerIdAndIsExternalOrderByOrderDateDesc(Long customerId, Boolean isExternal);

    /**
     * Find order history entries by order type.
     */
    List<OrderHistory> findByCustomerIdAndOrderTypeId(Long customerId, Integer orderTypeId);

    /**
     * Find order history entries within a date range.
     */
    @Query("SELECT oh FROM OrderHistory oh WHERE oh.customer.id = :customerId " +
           "AND oh.orderDate BETWEEN :startDate AND :endDate ORDER BY oh.orderDate DESC")
    List<OrderHistory> findByCustomerIdAndDateRange(
            @Param("customerId") Long customerId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);

    /**
     * Count order history entries for a customer.
     */
    long countByCustomerId(Long customerId);
}