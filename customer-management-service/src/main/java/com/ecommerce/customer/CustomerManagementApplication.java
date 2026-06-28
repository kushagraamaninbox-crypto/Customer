package com.ecommerce.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Customer Management Microservice - Main Application.
 * <p>
 * Extracted from the EcommerceWeb monolithic application.
 * Handles customer CRUD operations and order history management.
 * </p>
 */
@SpringBootApplication
public class CustomerManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerManagementApplication.class, args);
    }
}