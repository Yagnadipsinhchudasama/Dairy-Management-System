package com.example.DairyManagement.dao;

import com.example.DairyManagement.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer> findAll();

    Customer findById(int id);

    Customer findByName(String name);
    
    void deleteById(int id);
}
