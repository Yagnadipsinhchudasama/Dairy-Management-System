package com.example.DairyManagement.service;

import java.util.Date;
import java.util.List;

import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.MilkPurchase;
import com.example.DairyManagement.entity.MilkSell;

public interface MilkSellService {
	
	void save(MilkSell themp);	
	
    List<MilkSell> findAllTransaction();
    
    List<MilkSell> findForCustomer(int id);
    
    void update(MilkSell themp);
    
    void deleteTransaction(int id);
    
    void deleteTransactionForCustomer(int id);
    
    List<MilkSell> findByCustomerAndMonthAndYear(int id,int month,int year);
    
    List<MilkSell> findByType(String type);
    
    List<MilkSell> findForToday();
}
