package com.ecommerce.customer.entity.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Enum representing customer types.
 * Migrated from the monolith's CustomerType constant class.
 */
@Getter
@RequiredArgsConstructor
public enum CustomerType {

    B2C(1, "B2C", "Business to Consumer"),
    B2B(2, "B2B", "Business to Business"),
    RESELLER(3, "RESELLER", "Reseller"),
    WHOLESALE(4, "WHOLESALE", "Wholesale");

    private final int id;
    private final String code;
    private final String description;

    /**
     * Find CustomerType by its integer ID.
     *
     * @param id the type ID
     * @return the matching CustomerType
     * @throws IllegalArgumentException if no match found
     */
    public static CustomerType fromId(int id) {
        for (CustomerType type : values()) {
            if (type.id == id) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown CustomerType id: " + id);
    }

    /**
     * Find CustomerType by its code.
     *
     * @param code the type code
     * @return the matching CustomerType
     * @throws IllegalArgumentException if no match found
     */
    public static CustomerType fromCode(String code) {
        for (CustomerType type : values()) {
            if (type.code.equalsIgnoreCase(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown CustomerType code: " + code);
    }
}