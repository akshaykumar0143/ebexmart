package com.ebexmart.controller;
import com.ebexmart.controller.OrderController;
import com.ebexmart.entity.Order;
import com.ebexmart.service.OrderServiceImpl;
import com.ebexmart.dto.OrderRequest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderServiceImpl orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void addOrder_shouldReturn201() throws Exception {
        OrderRequest request = new OrderRequest();
        request.setOrderNumber("ORD12345");
        request.setAmount(new BigDecimal("500"));
        request.setCustomerCode("CUST01");

        doNothing().when(orderService).addOrder(any(OrderRequest.class));

        mockMvc.perform(post("/order/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message")
                        .value("Order Data Saved to DB"))
                .andExpect(jsonPath("$.statusCode").value(201));

        verify(orderService).addOrder(any(OrderRequest.class));
    }

    @Test
    void viewAllOrders_shouldReturnList() throws Exception {
        when(orderService.viewOrder())
                .thenReturn(List.of(new Order(), new Order()));

        mockMvc.perform(get("/order/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(orderService).viewOrder();
    }

    @Test
    void viewOrderById_shouldReturnAccepted() throws Exception {
        doNothing().when(orderService).viewOrderById(1L);

        mockMvc.perform(get("/order/order/{id}", 1L))
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.message")
                        .value("Result based on Id"))
                .andExpect(jsonPath("$.statusCode").value(200));

        verify(orderService).viewOrderById(1L);
    }

    @Test
    void filterOrders_shouldReturnFilteredList() throws Exception {
        when(orderService.filterOrders(
                any(BigDecimal.class),
                any(BigDecimal.class),
                anyString()))
                .thenReturn(List.of(new Order()));

        mockMvc.perform(get("/order/filter")
                        .param("minAmount", "100")
                        .param("maxAmount", "1000")
                        .param("customerCode", "CUST01"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        verify(orderService).filterOrders(
                any(BigDecimal.class),
                any(BigDecimal.class),
                anyString());
    }
}


