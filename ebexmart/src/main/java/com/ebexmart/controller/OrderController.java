package com.ebexmart.controller;

import com.ebexmart.dto.ErrorResponse;
import com.ebexmart.dto.OrderRequest;
import com.ebexmart.entity.Order;
import com.ebexmart.service.OrderServiceImpl;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    OrderServiceImpl orderService;

    @PostMapping("/add")
    public ResponseEntity<ErrorResponse> addOrder(@Valid @RequestBody OrderRequest order) {
            orderService.addOrder(order);
            return ResponseEntity.status(HttpStatus.CREATED).body(new ErrorResponse("Order Data Saved to DB", 201));
    }

    @GetMapping("/orders")
    public List<Order> viewAllOrder(){
        return orderService.viewOrder();
    }

    @GetMapping("/order/{id}") public ResponseEntity<ErrorResponse> OrderById(@PathVariable Long id){
        orderService.viewOrderById(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(new ErrorResponse("Result based on Id", 200));

    }

    @GetMapping("/filter")
    public ResponseEntity<List<Order>> filterOrders(
            @RequestParam(required = false) BigDecimal minAmount,
            @RequestParam(required = false) BigDecimal maxAmount,
            @RequestParam(required = false) String customerCode) {

        return ResponseEntity.ok(
                orderService.filterOrders(minAmount, maxAmount, customerCode)
        );
    }
}
