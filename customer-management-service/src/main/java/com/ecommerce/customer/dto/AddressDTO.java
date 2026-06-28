package com.ecommerce.customer.dto;

import lombok.*;

/**
 * DTO for customer address data.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressDTO {

    private Long id;
    private String addressType;
    private String streetAddress;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private Boolean isDefault;
}