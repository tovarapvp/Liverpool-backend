package com.liverpool.customers.service;

import com.liverpool.customers.dto.CustomerDTO;
import com.liverpool.customers.model.Customer;

import java.util.List;

public interface ICustomerService {

    List<Customer> getAllCustomers();

    Customer getCustomerById(Long id);

    Customer createCustomer(CustomerDTO dto);

    Customer updateCustomer(Long id, CustomerDTO dto);

    void deleteCustomer(Long id);
}
