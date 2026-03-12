package com.ebexmart.service;

import com.ebexmart.entity.Customer;

import java.util.List;

public interface CustomerService {
    Customer addCustomer(Customer customer);
    List<Customer> viewCustomerDetails() throws InterruptedException;
    Customer viewCustomerById(Long id);
    void deleteCustomer(Long id);
    Customer updateCustomer(Customer customer, Long id);


}
