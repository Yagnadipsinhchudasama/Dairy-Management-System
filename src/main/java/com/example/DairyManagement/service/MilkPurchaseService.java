package com.example.DairyManagement.service;

import java.util.List;

import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.MilkPurchase;
	
public interface MilkPurchaseService {

	void save(MilkPurchase themp);
	
    List<MilkPurchase> findAllTransaction();
    
    List<MilkPurchase> findForCustomer(int  id);
    
    void update(MilkPurchase themp);
    
    void deleteTransaction(int id);
    
    void deleteTransactionForCustomer(Customer theCustomer);
    
     List<MilkPurchase> findByCustomerAndMonthAndYear(int id,int month,int year);
     
     List<MilkPurchase> findBytype(String type);
     
     List<MilkPurchase> findForToday();
}
