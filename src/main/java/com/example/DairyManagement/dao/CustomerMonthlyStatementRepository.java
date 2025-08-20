package com.example.DairyManagement.dao;

import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.CustomerMonthlyStatement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerMonthlyStatementRepository extends JpaRepository<CustomerMonthlyStatement, Integer> {

    List<CustomerMonthlyStatement> findAll();

    List<CustomerMonthlyStatement> findByCustomer(Customer customer);

    CustomerMonthlyStatement findByCustomerAndMonthAndYear(Customer theCustomer,int month,int year);
    
    List<CustomerMonthlyStatement> findByCustomerAndYear(Customer customer,int year);
    
    void deleteById(int id);

    void deleteByCustomer(Customer theCustomer);
    
}
