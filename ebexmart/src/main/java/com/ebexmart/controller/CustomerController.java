package com.ebexmart.controller;

import com.ebexmart.dto.ErrorResponse;
import com.ebexmart.entity.Customer;
import com.ebexmart.entity.CustomerDocument;
import com.ebexmart.repository.CustomerMongoRespository;
import com.ebexmart.service.CustomerServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired private CustomerServiceImpl customerService;
    
    @PostMapping("/add")
    public ResponseEntity<ErrorResponse> addCustomerDetails(@Valid @RequestBody Customer customer) {
        customerService.addCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ErrorResponse("Customer Data saved in db", 201));
    }

    @GetMapping("/info")
    public List<Customer> getCustomer() throws InterruptedException {
        return customerService.viewCustomerDetails();
    }

    @GetMapping("/customer/{id}")
    public Customer getCustomerById(@PathVariable Long id){
        return customerService.viewCustomerById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ErrorResponse> updateCustomer(@RequestBody Customer customer, @PathVariable Long id){
            customerService.updateCustomer(customer, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(new  ErrorResponse("Customer Record Updated", 201));
    }

    @DeleteMapping("/delete/{id}")
    private ResponseEntity<ErrorResponse> deleteCustomer(@PathVariable Long id){
         customerService.deleteCustomer(id);
         return ResponseEntity.ok(new ErrorResponse("Customer Record Deleted", 200));
    }

    @PostMapping("/mongo/add")
    public CustomerDocument addCustomerWithMango(@Valid @RequestBody CustomerDocument customer){
        return customerService.addCustomerWithMongo(customer);
    }

    @GetMapping("/mongo/data")
    public List<CustomerDocument> getAllMongoData(){
        return customerService.getAllmongotDatafromDB();
    }
}
