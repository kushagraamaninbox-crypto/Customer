package com.ecommerce.customer.controller;

import com.ecommerce.customer.dto.OrderHistoryCreateRequest;
import com.ecommerce.customer.dto.OrderHistoryDTO;
import com.ecommerce.customer.exception.GlobalExceptionHandler;
import com.ecommerce.customer.exception.ResourceNotFoundException;
import com.ecommerce.customer.service.OrderHistoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
@DisplayName("OrderHistoryController")
class OrderHistoryControllerTest {

    private static final Long CUSTOMER_ID = 42L;
    private static final Long ORDER_HISTORY_ID = 7L;
    private static final LocalDateTime ORDER_DATE = LocalDateTime.of(2026, 6, 26, 9, 30);

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @Mock
    private OrderHistoryService orderHistoryService;

    @InjectMocks
    private OrderHistoryController orderHistoryController;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        mockMvc = MockMvcBuilders.standaloneSetup(orderHistoryController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    /**
     * Verifies that a valid add-order-history request is delegated to the service and returns HTTP 201
     * with the standardized success envelope and created order history payload.
     */
    @Test
    @DisplayName("should create order history when request is valid")
    void shouldCreateOrderHistoryWhenRequestIsValid() throws Exception {
        OrderHistoryCreateRequest request = validCreateRequest();
        OrderHistoryDTO createdOrderHistory = orderHistoryDto();
        when(orderHistoryService.addOrderHistory(eq(CUSTOMER_ID), any(OrderHistoryCreateRequest.class)))
                .thenReturn(createdOrderHistory);

        mockMvc.perform(post("/api/v1/customers/{customerId}/order-history", CUSTOMER_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Order history entry created successfully"))
                .andExpect(jsonPath("$.data.id").value(ORDER_HISTORY_ID))
                .andExpect(jsonPath("$.data.customerId").value(CUSTOMER_ID))
                .andExpect(jsonPath("$.data.orderNumber").value("ORD-2026-0001"))
                .andExpect(jsonPath("$.data.isExternal").value(false));

        verify(orderHistoryService).addOrderHistory(eq(CUSTOMER_ID), any(OrderHistoryCreateRequest.class));
    }

    /**
     * Verifies that missing required fields in an add-order-history request fail validation, return HTTP 400,
     * and do not call the service layer.
     */
    @Test
    @DisplayName("should reject create request when required fields are missing")
    void shouldRejectCreateRequestWhenRequiredFieldsAreMissing() throws Exception {
        OrderHistoryCreateRequest invalidRequest = OrderHistoryCreateRequest.builder()
                .representative("Customer Support")
                .build();

        mockMvc.perform(post("/api/v1/customers/{customerId}/order-history", CUSTOMER_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.fieldErrors").isArray());

        verifyNoInteractions(orderHistoryService);
    }

    /**
     * Verifies that retrieving order history without the includeExternal request parameter passes a null filter
     * to the service and returns all entries in the standardized success envelope.
     */
    @Test
    @DisplayName("should get order history with null external filter when request parameter is absent")
    void shouldGetOrderHistoryWithNullExternalFilterWhenRequestParameterIsAbsent() throws Exception {
        OrderHistoryDTO firstOrderHistory = orderHistoryDto();
        OrderHistoryDTO secondOrderHistory = orderHistoryDto(ORDER_HISTORY_ID + 1, "ORD-2026-0002", true, "Customer requested standard delivery");
        when(orderHistoryService.getOrderHistoryByCustomerId(CUSTOMER_ID, null))
                .thenReturn(List.of(firstOrderHistory, secondOrderHistory));

        mockMvc.perform(get("/api/v1/customers/{customerId}/order-history", CUSTOMER_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Operation completed successfully"))
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.data[0].orderNumber").value("ORD-2026-0001"))
                .andExpect(jsonPath("$.data[1].isExternal").value(true));

        verify(orderHistoryService).getOrderHistoryByCustomerId(CUSTOMER_ID, null);
    }

    /**
     * Verifies that retrieving order history with includeExternal=false forwards the filter value to the service
     * and returns only the filtered entries supplied by the service.
     */
    @Test
    @DisplayName("should get order history using includeExternal filter")
    void shouldGetOrderHistoryUsingIncludeExternalFilter() throws Exception {
        when(orderHistoryService.getOrderHistoryByCustomerId(CUSTOMER_ID, false))
                .thenReturn(List.of(orderHistoryDto()));

        mockMvc.perform(get("/api/v1/customers/{customerId}/order-history", CUSTOMER_ID)
                        .param("includeExternal", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.length()").value(1))
                .andExpect(jsonPath("$.data[0].isExternal").value(false));

        verify(orderHistoryService).getOrderHistoryByCustomerId(CUSTOMER_ID, false);
    }

    /**
     * Verifies that retrieving a single order history entry delegates with both customer and order-history IDs
     * and returns the matching payload in the standardized success envelope.
     */
    @Test
    @DisplayName("should get order history by id when entry exists")
    void shouldGetOrderHistoryByIdWhenEntryExists() throws Exception {
        when(orderHistoryService.getOrderHistoryById(CUSTOMER_ID, ORDER_HISTORY_ID))
                .thenReturn(orderHistoryDto());

        mockMvc.perform(get("/api/v1/customers/{customerId}/order-history/{orderHistoryId}", CUSTOMER_ID, ORDER_HISTORY_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(ORDER_HISTORY_ID))
                .andExpect(jsonPath("$.data.customerId").value(CUSTOMER_ID));

        verify(orderHistoryService).getOrderHistoryById(CUSTOMER_ID, ORDER_HISTORY_ID);
    }

    /**
     * Verifies that a missing order history entry is translated by the global exception handler into HTTP 404
     * with a structured error response.
     */
    @Test
    @DisplayName("should return not found when order history entry does not exist")
    void shouldReturnNotFoundWhenOrderHistoryEntryDoesNotExist() throws Exception {
        when(orderHistoryService.getOrderHistoryById(CUSTOMER_ID, ORDER_HISTORY_ID))
                .thenThrow(new ResourceNotFoundException("OrderHistory", "id", ORDER_HISTORY_ID));

        mockMvc.perform(get("/api/v1/customers/{customerId}/order-history/{orderHistoryId}", CUSTOMER_ID, ORDER_HISTORY_ID))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("OrderHistory not found with id: '7'"));

        verify(orderHistoryService).getOrderHistoryById(CUSTOMER_ID, ORDER_HISTORY_ID);
    }

    /**
     * Verifies that a valid update request delegates to the service and returns HTTP 200 with an updated
     * order history response and the expected update success message.
     */
    @Test
    @DisplayName("should update order history when request is valid")
    void shouldUpdateOrderHistoryWhenRequestIsValid() throws Exception {
        OrderHistoryCreateRequest request = validCreateRequest("ORD-2026-0001", 1, ORDER_DATE, "Updated delivery preference");
        OrderHistoryDTO updatedOrderHistory = orderHistoryDto(ORDER_HISTORY_ID, "ORD-2026-0001", false, "Updated delivery preference");
        when(orderHistoryService.updateOrderHistory(eq(CUSTOMER_ID), eq(ORDER_HISTORY_ID), any(OrderHistoryCreateRequest.class)))
                .thenReturn(updatedOrderHistory);

        mockMvc.perform(put("/api/v1/customers/{customerId}/order-history/{orderHistoryId}", CUSTOMER_ID, ORDER_HISTORY_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Order history entry updated successfully"))
                .andExpect(jsonPath("$.data.note").value("Updated delivery preference"));

        verify(orderHistoryService).updateOrderHistory(eq(CUSTOMER_ID), eq(ORDER_HISTORY_ID), any(OrderHistoryCreateRequest.class));
    }

    /**
     * Verifies that invalid update payloads are rejected before service invocation and produce a validation
     * error response containing HTTP 400 status metadata.
     */
    @Test
    @DisplayName("should reject update request when order number is blank")
    void shouldRejectUpdateRequestWhenOrderNumberIsBlank() throws Exception {
        OrderHistoryCreateRequest invalidRequest = validCreateRequest("   ", 1, ORDER_DATE, "Customer requested standard delivery");

        mockMvc.perform(put("/api/v1/customers/{customerId}/order-history/{orderHistoryId}", CUSTOMER_ID, ORDER_HISTORY_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'orderNumber')]").exists());

        verifyNoInteractions(orderHistoryService);
    }

    /**
     * Verifies that deleting an order history entry delegates to the service and returns the expected success
     * message with a null data payload.
     */
    @Test
    @DisplayName("should delete order history when entry exists")
    void shouldDeleteOrderHistoryWhenEntryExists() throws Exception {
        doNothing().when(orderHistoryService).deleteOrderHistory(CUSTOMER_ID, ORDER_HISTORY_ID);

        mockMvc.perform(delete("/api/v1/customers/{customerId}/order-history/{orderHistoryId}", CUSTOMER_ID, ORDER_HISTORY_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Order history entry deleted successfully"))
                .andExpect(jsonPath("$.data").doesNotExist());

        verify(orderHistoryService).deleteOrderHistory(CUSTOMER_ID, ORDER_HISTORY_ID);
    }

    private OrderHistoryCreateRequest validCreateRequest() {
        return validCreateRequest("ORD-2026-0001", 1, ORDER_DATE, "Customer requested standard delivery");
    }

    private OrderHistoryCreateRequest validCreateRequest(String orderNumber, Integer orderTypeId,
                                                         LocalDateTime orderDate, String note) {
        return OrderHistoryCreateRequest.builder()
                .orderNumber(orderNumber)
                .orderTypeId(orderTypeId)
                .orderDate(orderDate)
                .representative("Customer Support")
                .note(note)
                .recordType("STANDARD")
                .isExternal(false)
                .createWorkQueue(true)
                .workQueueTypeId(3)
                .workQueueReason("Follow-up required")
                .workQueueDueDate(LocalDate.of(2026, 6, 30))
                .workQueueNotes("Confirm delivery address")
                .build();
    }

    private OrderHistoryDTO orderHistoryDto() {
        return orderHistoryDto(ORDER_HISTORY_ID, "ORD-2026-0001", false, "Customer requested standard delivery");
    }

    private OrderHistoryDTO orderHistoryDto(Long id, String orderNumber, Boolean isExternal, String note) {
        return OrderHistoryDTO.builder()
                .id(id)
                .customerId(CUSTOMER_ID)
                .orderNumber(orderNumber)
                .orderTypeId(1)
                .orderTypeDescription("Online Order")
                .orderDate(ORDER_DATE)
                .representative("Customer Support")
                .note(note)
                .recordType("STANDARD")
                .isExternal(isExternal)
                .workQueueCreated(true)
                .workQueueTypeId(3)
                .workQueueReason("Follow-up required")
                .workQueueDueDate(LocalDate.of(2026, 6, 30))
                .workQueueNotes("Confirm delivery address")
                .createdAt(ORDER_DATE.minusDays(1))
                .updatedAt(ORDER_DATE)
                .build();
    }
}
