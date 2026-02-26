package com.liverpool.customers.service;

import com.liverpool.customers.dto.CustomerDTO;
import com.liverpool.customers.exception.ResourceNotFoundException;
import com.liverpool.customers.exception.DuplicateResourceException;
import com.liverpool.customers.model.Customer;
import com.liverpool.customers.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CustomerService implements ICustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional(readOnly = true)
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }

    public Customer createCustomer(CustomerDTO dto) {
        if (customerRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("A customer with email '" + dto.getEmail() + "' already exists");
        }

        Customer customer = new Customer();
        mapDtoToEntity(dto, customer);
        return customerRepository.save(customer);
    }

    public Customer updateCustomer(Long id, CustomerDTO dto) {
        Customer customer = getCustomerById(id);

        if (!customer.getEmail().equals(dto.getEmail()) && customerRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("A customer with email '" + dto.getEmail() + "' already exists");
        }

        mapDtoToEntity(dto, customer);
        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }

    private void mapDtoToEntity(CustomerDTO dto, Customer customer) {
        customer.setFirstName(dto.getFirstName());
        customer.setLastNamePaternal(dto.getLastNamePaternal());
        customer.setLastNameMaternal(dto.getLastNameMaternal());
        customer.setEmail(dto.getEmail());
        customer.setShippingAddress(dto.getShippingAddress());
    }
}
