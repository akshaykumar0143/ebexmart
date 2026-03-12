package com.ebexmart.service;

import com.ebexmart.entity.Customer;
import com.ebexmart.entity.Order;
import org.hibernate.mapping.Join;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class OrderSpecification {
    public static Specification<Order> hasMinAmount(BigDecimal minAmount) {
        return (root, query, cb) ->
                minAmount == null ? null : cb.greaterThanOrEqualTo(root.get("amount"), minAmount);
    }

    public static Specification<Order> hasMaxAmount(BigDecimal maxAmount) {
        return (root, query, cb) ->
                maxAmount == null ? null : cb.lessThanOrEqualTo(root.get("amount"), maxAmount);
    }


}
