package com.ecommerce.customer.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * JPA Entity for the order_history table.
 * Maps to the monolith's OrderHistoryVO.
 */
@Entity
@Table(name = "order_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "order_number", nullable = false, length = 50)
    private String orderNumber;

    @Column(name = "order_type_id", nullable = false)
    private Integer orderTypeId;

    @Column(name = "order_date", nullable = false)
    private LocalDateTime orderDate;

    @Column(length = 100)
    private String representative;

    @Column(columnDefinition = "TEXT")
    private String note;

    @Column(name = "record_type", length = 30)
    @Builder.Default
    private String recordType = "INTERNAL";

    @Column(name = "is_external")
    @Builder.Default
    private Boolean isExternal = false;

    @Column(name = "work_queue_created")
    @Builder.Default
    private Boolean workQueueCreated = false;

    @Column(name = "work_queue_type_id")
    private Integer workQueueTypeId;

    @Column(name = "work_queue_reason", length = 255)
    private String workQueueReason;

    @Column(name = "work_queue_due_date")
    private LocalDate workQueueDueDate;

    @Column(name = "work_queue_notes", columnDefinition = "TEXT")
    private String workQueueNotes;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}