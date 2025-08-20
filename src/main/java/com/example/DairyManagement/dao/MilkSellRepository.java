package com.example.DairyManagement.dao;

import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.MilkPurchase;
import com.example.DairyManagement.entity.MilkSell;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface MilkSellRepository extends JpaRepository<MilkSell, Integer> {

    MilkSell findById(int id);

    List<MilkSell> findAll();

    List<MilkSell> findByCustomer(Customer theCustomer);

    void deleteById(int id);

    void deleteByCustomer(Customer customer);
    
    List<MilkSell> findByMilkType(String milktype);
    
    List<MilkSell> findByDate(Date d);
    
}