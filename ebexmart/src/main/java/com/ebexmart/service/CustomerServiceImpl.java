package com.ebexmart.service;

import com.ebexmart.entity.Customer;
import com.ebexmart.entity.CustomerDocument;
import com.ebexmart.repository.CustomerMongoRespository;
import com.ebexmart.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired private CustomerRepository customerRepo;
    @Autowired private CustomerMongoRespository customerMongoRespository;

    @Override
    public Customer addCustomer(Customer customer) {
       return  customerRepo.save(customer);

    }

    @Override
    @Cacheable(value = "getCustomerCache")
    public List<Customer> viewCustomerDetails() throws InterruptedException {
        Thread.sleep(8000);
        return customerRepo.findAll();
    }

    @Override
    public Customer viewCustomerById(Long id) {
        return  customerRepo.findById(id).orElseThrow(() -> new ResourceAccessException( "Id not found"));
    }

    @Override
    @CacheEvict(value = "customerCache", key = "#id")
    public void deleteCustomer(Long id) {
        Customer delete = customerRepo.findById(id).orElseThrow( () -> new ResourceAccessException("Customer Id invalid"));
        customerRepo.delete(delete);
    }

    @Override
    @CachePut(value = "customerCache", key = "#id")
    public Customer updateCustomer(Customer customer, Long id) {
        Customer exists = customerRepo.findById(id).orElseThrow(() -> new RuntimeException( "Customer Id not found"));
        exists.setName(customer.getName());
        exists.setMobileNumber(customer.getMobileNumber());
        exists.setEmail(customer.getEmail());
        exists.setStatus(customer.getStatus());
        return customerRepo.save(exists);
    }

    public CustomerDocument addCustomerWithMongo(CustomerDocument customers){
        customers.setCreatedAt(LocalDateTime.now());
        return customerMongoRespository.save(customers);
    }

    public List<CustomerDocument> getAllmongotDatafromDB() {
        return customerMongoRespository.findAll();
    }
}
