package com.ecommerce.customer.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for customer response data.
 * Maps to the monolith's CustomerSummaryVO.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomerDTO {

    private Long id;
    private String customerCode;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dateOfBirth;
    private LocalDate joinedDate;
    private String preferredLanguage;
    private Boolean specialAssistance;
    private Boolean testCustomer;
    private String customerType;
    private String customerTypeDescription;
    private String loyaltyLevel;
    private Boolean marketingOptIn;
    private String dayPhone;
    private String eveningPhone;
    private String mobilePhone;
    private Boolean prospect;
    private String recommendationEngineUrl;
    private List<AddressDTO> addresses;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}