package com.example.DairyManagement.service;

import java.util.List;

import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.CustomerMonthlyStatement;

public interface CustomerMonthlyStatementService {	

	void save(Customer cmer,int month,int year);
	
    List<CustomerMonthlyStatement> findAll();
    
    List<CustomerMonthlyStatement> findForCustomer(int id);
    
    CustomerMonthlyStatement findForCustomerByMonthAndYear(int id,int month,int year);
    
    void upgrad(Customer cmer,int month,int year,CustomerMonthlyStatement cmt);
    
    void deleteTransaction(int id);
    
    void deleteTransactionForCustomer(int id);
    
    void deleteTransactionForCustomerByYear(int id,int year);

	void saveOrUpdate(Customer customer, int month, int year);	
}
