package com.example.DairyManagement.service;

import java.util.List;

import com.example.DairyManagement.entity.Customer;

public interface CustomerService {
	public List<Customer> findAll();
	
	public Customer findById(int id);
	
	public void save(Customer thecustomer);	
	
	public void update(Customer thecustomer);
	
	public Customer findByName(String thename);
	
	public void deleteById(int id);
}
