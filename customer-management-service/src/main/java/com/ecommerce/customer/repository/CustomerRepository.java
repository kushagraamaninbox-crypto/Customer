package com.ecommerce.customer.repository;

import com.ecommerce.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA Repository for Customer entity.
 * Replaces the monolith's CustomerDAO.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    /**
     * Find a customer by email.
     */
    Optional<Customer> findByEmail(String email);

    /**
     * Find a customer by customer code.
     */
    Optional<Customer> findByCustomerCode(String customerCode);

    /**
     * Find all customers by customer type ID.
     */
    List<Customer> findByCustomerTypeId(Integer customerTypeId);

    /**
     * Find customers by last name (case-insensitive).
     */
    @Query("SELECT c FROM Customer c WHERE LOWER(c.lastName) LIKE LOWER(CONCAT('%', :lastName, '%'))")
    List<Customer> findByLastNameContainingIgnoreCase(@Param("lastName") String lastName);

    /**
     * Find all prospect customers.
     */
    List<Customer> findByProspectTrue();

    /**
     * Find customers by loyalty level.
     */
    List<Customer> findByLoyaltyLevel(String loyaltyLevel);

    /**
     * Check if a customer with the given email exists.
     */
    boolean existsByEmail(String email);

    /**
     * Check if a customer with the given customer code exists.
     */
    boolean existsByCustomerCode(String customerCode);
}