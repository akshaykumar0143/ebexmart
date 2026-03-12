package com.ebexmart.service;

import com.ebexmart.customexceptionhandling.ResourceNotFoundException;
import com.ebexmart.dto.OrderRequest;
import com.ebexmart.entity.Customer;
import com.ebexmart.entity.Order;
import com.ebexmart.repository.CustomerRepository;
import com.ebexmart.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{
    @Autowired private OrderRepository orderRepo;
    @Autowired private CustomerRepository customerRepo;
    @Override
    public Order addOrder(OrderRequest request) {
        Customer customer = customerRepo
                .findByCustomerCode(request.getCustomerCode())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found: " + request.getCustomerCode()));

        Order order = new Order();
        order.setOrderNumber(request.getOrderNumber());
        order.setAmount(request.getAmount());
        order.setCustomer(customer);

        return orderRepo.save(order) ;
    }

    @Override
    public List<Order> viewOrder() {
        return orderRepo.findAll();
    }

    @Override
    public void viewOrderById(Long id) {
        orderRepo.findById(id);
    }

    public List<Order> filterOrders(
            BigDecimal minAmount,
            BigDecimal maxAmount,
            String customerCode) {

        Specification<Order> spec = Specification
                .where(OrderSpecification.hasMinAmount(minAmount))
                .and(OrderSpecification.hasMaxAmount(maxAmount));

        List<Order> orders = orderRepo.findAll(spec);

        if (orders.isEmpty()) {
            throw new ResourceNotFoundException("No orders found with given filters");
        }

        return orders;
    }
}
