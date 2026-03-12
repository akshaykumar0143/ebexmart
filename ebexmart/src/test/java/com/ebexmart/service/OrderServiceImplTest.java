package com.ebexmart.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.*;

import com.ebexmart.customexceptionhandling.ResourceNotFoundException;
import com.ebexmart.dto.OrderRequest;
import com.ebexmart.entity.Customer;
import com.ebexmart.entity.Order;
import com.ebexmart.repository.CustomerRepository;
import com.ebexmart.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepo;

    @Mock
    private CustomerRepository customerRepo;

    @InjectMocks
    private OrderServiceImpl orderService;


    @Test
    void testAddOrder_Success() {
        // Arrange
        OrderRequest request = new OrderRequest();
        request.setOrderNumber("ORD12345");
        request.setAmount(new BigDecimal("500"));
        request.setCustomerCode("CUST01");

        Customer customer = new Customer();
        customer.setId(1L);
        customer.setCustomerCode("CUST01");

        when(customerRepo.findByCustomerCode("CUST01"))
                .thenReturn(Optional.of(customer));

        when(orderRepo.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Order savedOrder = orderService.addOrder(request);

        // Assert
        assertNotNull(savedOrder);
        assertEquals("ORD12345", savedOrder.getOrderNumber());
        assertEquals(new BigDecimal("500"), savedOrder.getAmount());
        assertEquals(customer, savedOrder.getCustomer());

        verify(customerRepo).findByCustomerCode("CUST01");
        verify(orderRepo).save(any(Order.class));
    }

    @Test
    void testViewOrder() {
        List<Order> orders = List.of(new Order(), new Order());

        when(orderRepo.findAll()).thenReturn(orders);

        List<Order> result = orderService.viewOrder();

        assertEquals(2, result.size());
        verify(orderRepo).findAll();
    }
    @Test
    void testFilterOrders_Success() {
        List<Order> orders = List.of(new Order());

        when(orderRepo.findAll(any(Specification.class)))
                .thenReturn(orders);

        List<Order> result = orderService.filterOrders(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                null
        );

        assertFalse(result.isEmpty());
        verify(orderRepo).findAll(any(Specification.class));
    }

    @Test
    void testFilterOrders_NoOrdersFound() {
        when(orderRepo.findAll(any(Specification.class)))
                .thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class,
                () -> orderService.filterOrders(
                        new BigDecimal("100"),
                        new BigDecimal("500"),
                        null
                ));
    }
}

