package com.ebexmart.service;

import com.ebexmart.entity.Customer;
import com.ebexmart.repository.CustomerRepository;
import com.ebexmart.utils.Status;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.AssertionErrors;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static com.ebexmart.utils.Status.ACTIVE;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceImplTest {
    @Mock
    private CustomerRepository customerRepo;

    @InjectMocks
    private CustomerServiceImpl customerService;

    @Test
    void testAddCustomer() {
        Customer customer = new Customer(1L, "ABC123", "Akshay",
                99999999L, ACTIVE, LocalDateTime.now(), "a@gmail.com"  );

        Mockito.when(customerRepo.save(customer)).thenReturn(customer);

        Customer savedCustomer = customerService.addCustomer(customer);

        AssertionErrors.assertNotNull("Customer should not be null", savedCustomer);
        AssertionErrors.assertEquals("Customer name mismatch", "Akshay", savedCustomer.getName());
        Mockito.verify(customerRepo, Mockito.times(1)).save(customer);
    }

    @Test
    void testViewCustomerDetails() throws InterruptedException {
        List<Customer> customers = Arrays.asList(
                new Customer(1L, "ABC123", "Akshay",
                        99999999L, ACTIVE, LocalDateTime.now(), "a@gmail.com" ),
                new Customer(2L, "ABC124", "Kumar",
                        999999998L, ACTIVE, LocalDateTime.now(), "b@gmail.com" )
        );

        Mockito.when(customerRepo.findAll()).thenReturn(customers);

        List<Customer> result = customerService.viewCustomerDetails();

        AssertionErrors.assertEquals("Customer name mismatch", 2, result.size());
        Mockito.verify(customerRepo).findAll();
    }

    @Test
    void testViewCustomerById_Success() {
        Customer customer = new Customer(1L, "ABC123", "Akshay",
                99999999L, ACTIVE, LocalDateTime.now(), "a@gmail.com" );

        Mockito.when(customerRepo.findById(1L)).thenReturn(Optional.of(customer));

        Customer result = customerService.viewCustomerById(1L);

        Customer savedCustomer = customerService.addCustomer(customer);
        AssertionErrors.assertNull("Customer should not be null", savedCustomer);
        Mockito.verify(customerRepo).findById(1L);
    }

    @Test
    void testDeleteCustomer() {
        Customer customer = new Customer(1L, "ABC123", "Akshay",
                99999999L, ACTIVE, LocalDateTime.now(), "a@gmail.com" );

        Mockito.when(customerRepo.findById(1L)).thenReturn(Optional.of(customer));
        Mockito.doNothing().when(customerRepo).delete(customer);

        customerService.deleteCustomer(1L);

        Mockito.verify(customerRepo).delete(customer);
    }


    @Test
    void testUpdateCustomer() {
        Customer existing = new Customer(1L, "ABC123", "Akshay",
                99999999L, ACTIVE, LocalDateTime.now(), "a@gmail.com");
        Customer updated = new Customer(2L, "ABC133", "bikas",
                999999L, ACTIVE, LocalDateTime.now(), "b@gmail.com");

        Mockito.when(customerRepo.findById(1L)).thenReturn(Optional.of(existing));
        Mockito.when(customerRepo.save(existing)).thenReturn(existing);

        Customer result = customerService.updateCustomer(updated, 1L);

        AssertionErrors.assertEquals("aksahy", "bikas", result.getName());

        AssertionErrors.assertEquals("mobile number" , 999999L, result.getMobileNumber());
        AssertionErrors.assertEquals("status", ACTIVE, result.getStatus());

        Mockito.verify(customerRepo).save(existing);
    }

}
