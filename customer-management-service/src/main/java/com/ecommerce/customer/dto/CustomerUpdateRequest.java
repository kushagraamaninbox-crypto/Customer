package com.ecommerce.customer.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

/**
 * DTO for updating an existing customer.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerUpdateRequest {

    @Size(max = 100, message = "First name must not exceed 100 characters")
    private String firstName;

    @Size(max = 100, message = "Last name must not exceed 100 characters")
    private String lastName;

    @Email(message = "Email must be a valid email address")
    @Size(max = 255, message = "Email must not exceed 255 characters")
    private String email;

    private LocalDate dateOfBirth;

    @Size(max = 20, message = "Preferred language must not exceed 20 characters")
    private String preferredLanguage;

    private Boolean specialAssistance;
    private Boolean testCustomer;

    @Min(value = 1, message = "Customer type ID must be at least 1")
    @Max(value = 4, message = "Customer type ID must be at most 4")
    private Integer customerTypeId;

    @Size(max = 20, message = "Loyalty level must not exceed 20 characters")
    private String loyaltyLevel;

    private Boolean marketingOptIn;

    @Size(max = 20, message = "Day phone must not exceed 20 characters")
    private String dayPhone;

    @Size(max = 20, message = "Evening phone must not exceed 20 characters")
    private String eveningPhone;

    @Size(max = 20, message = "Mobile phone must not exceed 20 characters")
    private String mobilePhone;

    private Boolean prospect;

    @Size(max = 500, message = "Recommendation engine URL must not exceed 500 characters")
    private String recommendationEngineUrl;
}