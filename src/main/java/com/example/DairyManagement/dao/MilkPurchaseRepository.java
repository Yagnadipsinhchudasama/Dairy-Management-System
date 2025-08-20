package com.example.DairyManagement.dao;

import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.MilkPurchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface MilkPurchaseRepository extends JpaRepository<MilkPurchase, Integer> {

    MilkPurchase findById(int id);

    List<MilkPurchase> findAll();

    List<MilkPurchase> findByCustomer(Customer theCustomer);

    void deleteById(int id);

    void deleteByCustomer(Customer customer); 
    
    List<MilkPurchase> findByMilkType(String milktype);
    
    
    List<MilkPurchase> findByDate(Date d);
}
