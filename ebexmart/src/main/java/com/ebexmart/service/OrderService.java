package com.ebexmart.service;

import com.ebexmart.dto.OrderRequest;
import com.ebexmart.entity.Order;

import java.util.List;

public interface OrderService {
    Order addOrder(OrderRequest order);
    List<Order> viewOrder();
    void viewOrderById(Long id);
}
