package com.ecommerce.customer.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO for creating an order history entry.
 * Maps to the monolith's OrderHistoryVO used in addOrderHistoryEntry.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderHistoryCreateRequest {

    @NotBlank(message = "Order number is required")
    @Size(max = 50, message = "Order number must not exceed 50 characters")
    private String orderNumber;

    @NotNull(message = "Order type ID is required")
    @Min(value = 1, message = "Order type ID must be at least 1")
    private Integer orderTypeId;

    @NotNull(message = "Order date is required")
    private LocalDateTime orderDate;

    @Size(max = 100, message = "Representative must not exceed 100 characters")
    private String representative;

    private String note;

    private String recordType;
    private Boolean isExternal;

    // Work queue fields
    private Boolean createWorkQueue;
    private Integer workQueueTypeId;
    private String workQueueReason;
    private LocalDate workQueueDueDate;
    private String workQueueNotes;
}