package com.example.DairyManagement.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DairyManagement.dao.CustomerRepository;
import com.example.DairyManagement.entity.Customer;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    public Customer findById(int id) {
        return customerRepository.findById(id);
    }

    @Override
    public void save(Customer theCustomer) {
        customerRepository.save(theCustomer);
    }

    @Override
    public void update(Customer theCustomer) {
        customerRepository.save(theCustomer);
    }

    @Override
    public Customer findByName(String theName) {
        return customerRepository.findByName(theName);
    }

    @Override
    public void deleteById(int id) {
        customerRepository.deleteById(id);
    }
}
