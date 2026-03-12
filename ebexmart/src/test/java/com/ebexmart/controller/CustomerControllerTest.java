package com.ebexmart.controller;

import com.ebexmart.entity.Customer;
import com.ebexmart.service.CustomerServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CustomerServiceImpl customerService;

    @Autowired
    private tools.jackson.databind.ObjectMapper objectMapper;

    @Test
    void addCustomer_shouldReturn201() throws Exception {
        Customer customer = new Customer();
        customer.setName("Akshay");
        customer.setEmail("a@gmail.com");

        doNothing().when(customerService).addCustomer(any(Customer.class));

        mockMvc.perform(post("/customer/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customer)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message")
                        .value("Customer Data saved in db"))
                .andExpect(jsonPath("$.statusCode").value(201));
    }

    @Test
    void getAllCustomers_shouldReturnList() throws Exception {
        when(customerService.viewCustomerDetails())
                .thenReturn(List.of(new Customer(), new Customer()));

        mockMvc.perform(get("/customer/customer"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getCustomerById_shouldReturnCustomer() throws Exception {
        Customer customer = new Customer();
        customer.setId(1L);
        customer.setName("Akshay");

        when(customerService.viewCustomerById(1L)).thenReturn(customer);

        mockMvc.perform(get("/customer/customer/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Akshay"));
    }

    @Test
    void updateCustomer_shouldReturn201() throws Exception {
        Customer customer = new Customer();
        customer.setName("Updated");

        when(customerService.updateCustomer(any(Customer.class), eq(1L)))
                .thenReturn(customer);

        mockMvc.perform(put("/customer/update/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customer)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message")
                        .value("Customer Record Updated"));
    }

    @Test
    void deleteCustomer_shouldReturn200() throws Exception {
        doNothing().when(customerService).deleteCustomer(1L);

        mockMvc.perform(delete("/customer/delete/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value("Customer Record Deleted"));
    }
}


