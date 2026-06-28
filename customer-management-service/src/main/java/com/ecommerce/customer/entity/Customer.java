package com.ecommerce.customer.entity;

import com.ecommerce.customer.entity.enums.CustomerType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * JPA Entity for the customers table.
 * Maps to the monolith's CustomerSummaryVO and CustomerBO.
 */
@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_code", nullable = false, unique = true, length = 50)
    private String customerCode;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "joined_date", nullable = false)
    private LocalDate joinedDate;

    @Column(name = "preferred_language", length = 20)
    @Builder.Default
    private String preferredLanguage = "English";

    @Column(name = "special_assistance")
    @Builder.Default
    private Boolean specialAssistance = false;

    @Column(name = "test_customer")
    @Builder.Default
    private Boolean testCustomer = false;

    @Column(name = "customer_type_id", nullable = false)
    private Integer customerTypeId;

    @Column(name = "loyalty_level", length = 20)
    @Builder.Default
    private String loyaltyLevel = "Standard";

    @Column(name = "marketing_opt_in")
    @Builder.Default
    private Boolean marketingOptIn = false;

    @Column(name = "day_phone", length = 20)
    private String dayPhone;

    @Column(name = "evening_phone", length = 20)
    private String eveningPhone;

    @Column(name = "mobile_phone", length = 20)
    private String mobilePhone;

    @Builder.Default
    private Boolean prospect = false;

    @Column(name = "recommendation_engine_url", length = 500)
    private String recommendationEngineUrl;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<CustomerAddress> addresses = new ArrayList<>();

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<OrderHistory> orderHistories = new ArrayList<>();

    /**
     * Get the CustomerType enum from the stored type ID.
     */
    @Transient
    public CustomerType getCustomerType() {
        return CustomerType.fromId(this.customerTypeId);
    }

    /**
     * Convenience method to add an address.
     */
    public void addAddress(CustomerAddress address) {
        addresses.add(address);
        address.setCustomer(this);
    }

    /**
     * Convenience method to remove an address.
     */
    public void removeAddress(CustomerAddress address) {
        addresses.remove(address);
        address.setCustomer(null);
    }
}