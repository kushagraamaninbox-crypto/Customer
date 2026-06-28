package com.ecommerce.customer.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO for order history response data.
 * Maps to the monolith's OrderHistoryVO.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderHistoryDTO {

    private Long id;
    private Long customerId;
    private String orderNumber;
    private Integer orderTypeId;
    private String orderTypeDescription;
    private LocalDateTime orderDate;
    private String representative;
    private String note;
    private String recordType;
    private Boolean isExternal;
    private Boolean workQueueCreated;
    private Integer workQueueTypeId;
    private String workQueueReason;
    private LocalDate workQueueDueDate;
    private String workQueueNotes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}