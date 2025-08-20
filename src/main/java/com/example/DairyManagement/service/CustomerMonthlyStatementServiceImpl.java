package com.example.DairyManagement.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.DairyManagement.dao.CustomerMonthlyStatementRepository;
import com.example.DairyManagement.dao.*;
import com.example.DairyManagement.entity.*;

@Service
public class CustomerMonthlyStatementServiceImpl implements CustomerMonthlyStatementService {

    private final CustomerMonthlyStatementRepository customerMonthlyStatementRepository;
    private final MilkPurchaseRepository milkPurchaseRepository;
    private final MilkSellRepository milkSellRepository;
    private final CustomerRepository customerRepository;	

    @Autowired
    public CustomerMonthlyStatementServiceImpl(CustomerMonthlyStatementRepository customerMonthlyStatementRepository,
    	MilkPurchaseRepository milkPurchaseRepository,MilkSellRepository milkSellRepository,CustomerRepository customerRepository) {
        this.customerMonthlyStatementRepository = customerMonthlyStatementRepository;
        this.milkPurchaseRepository=milkPurchaseRepository;
        this.milkSellRepository=milkSellRepository;
        this.customerRepository=customerRepository;
    }
 
    public void saveOrUpdate(Customer cmer,int month,int year)
    {
    	CustomerMonthlyStatement stmt = customerMonthlyStatementRepository.findByCustomerAndMonthAndYear(cmer, month, year);
    	if(stmt!=null)
    	{
    	 upgrad(cmer,month,year,stmt);
    	}
    	else {
    		save(cmer,month,year);
    	}
    }
    @Override
    public void save(Customer customer,int month,int year) {
    	
//    	int year = LocalDate.now().getYear();
    	
    	CustomerMonthlyStatement thestmt = new CustomerMonthlyStatement();
    	Generate(customer,month,year,thestmt);
        customerMonthlyStatementRepository.save(thestmt);
    }
    
    public void upgrad(Customer customer,int month,int year,CustomerMonthlyStatement thestmt)
    {
    	
    	if(year==0)
    	{
    		year = LocalDate.now().getYear();
    	}
    	Generate(customer,month,year,thestmt);
    	customerMonthlyStatementRepository.save(thestmt);
    }

    @Override
    public List<CustomerMonthlyStatement> findAll() {
        return customerMonthlyStatementRepository.findAll();
    }

    @Override
    public List<CustomerMonthlyStatement> findForCustomer(int id) {
    	Customer theCustomer = customerRepository.findById(id);
        return customerMonthlyStatementRepository.findByCustomer(theCustomer);
    }

    @Override
    public CustomerMonthlyStatement findForCustomerByMonthAndYear(int id,int month,int year) {
    	  if (year == 0) {
    	        year = LocalDate.now().getYear();
    	   }
    	Customer thecustomer = customerRepository.findById(id);
        return customerMonthlyStatementRepository.findByCustomerAndMonthAndYear(thecustomer,month,year);
    }	
	
	    @Override
	public void deleteTransaction(int id) {
		if (customerMonthlyStatementRepository.existsById(id)) {
		    customerMonthlyStatementRepository.deleteById(id);
		} else {
		    throw new RuntimeException("Customer monthly statement not found");
		    }
	}
	
	    @Override
	public void deleteTransactionForCustomer(int  id) {
		Customer theCustomer = customerRepository.findById(id);
	    customerMonthlyStatementRepository.deleteByCustomer(theCustomer);
	}
	    	
	    @Override
	    public void deleteTransactionForCustomerByYear(int id,int year)
	    {
	    	Customer customer = customerRepository.findById(id);
	    	List<CustomerMonthlyStatement> cmt = customerMonthlyStatementRepository.findByCustomerAndYear(customer, year);
	    	for(CustomerMonthlyStatement stmt : cmt)
	    	{
	    		customerMonthlyStatementRepository.delete(stmt);
	    	}
	    }
	    
	 public  void Generate(Customer customer,int month,int year,CustomerMonthlyStatement thestmt)
	    {
	    	List<MilkPurchase> milkp = milkPurchaseRepository.findByCustomer(customer);
	    	List<MilkSell> milks = milkSellRepository.findByCustomer(customer);
	    	
	    	List<MilkPurchase> mp = filterMilkPurchasesByMonthAndYear(milkp,month,year);
	    	List<MilkSell> ms = filterMilkPurchasesByMonthAndYearSell(milks,month,year);
	    	int totalc=0;
	    	int totalb=0;
	    	for(MilkPurchase mp1 : mp)
	    	{
	    		System.out.println(mp1.getMilkType());
	    		if(mp1.getMilkType().equals("cow"))
	    		{
	    			totalc+=mp1.getTotal();
	    		}
	    		else {
	    			totalb+=mp1.getTotal();
	    		}
	    	}
	    	
	    	for(MilkSell ms1 : ms)
	    	{
	    		if(ms1.getMilkType().equals("cow"))
	    		{
	    			totalc-=ms1.getTotal();
	    		}
	    		else {
	    			totalb-=ms1.getTotal();
	    		}
	    	}
	    	thestmt.setMonth(month);
	    	thestmt.setYear(year);
	    	thestmt.setCustomer(customer);
	    	thestmt.setTotalForCTypeMilk(totalc);
	    	thestmt.setTotalForBTypeMilk(totalb);
	    	thestmt.setAllTotal(totalc+totalb);
	    }
	    
	    
	public List<MilkPurchase> filterMilkPurchasesByMonthAndYear(List<MilkPurchase> purchases, int month, int year) {
	    	return purchases.stream()
	    		    .filter(p -> {
	    		        LocalDate purchaseDate;
	    		        if (p.getDate() instanceof java.sql.Date) {
	    		            purchaseDate = ((java.sql.Date) p.getDate()).toLocalDate();
	    		        } else {
	    		            purchaseDate = p.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
	    		        }
	    		        return purchaseDate.getMonthValue() == month && purchaseDate.getYear() == year;
	    		    })
	    		    .collect(Collectors.toList());
	    }   		
	    
	    
	public List<MilkSell> filterMilkPurchasesByMonthAndYearSell(List<MilkSell> purchases, int month, int year) {
	    	return purchases.stream()
	    		    .filter(p -> {
	    		        LocalDate purchaseDate;
	    		        if (p.getDate() instanceof java.sql.Date) {
	    		            purchaseDate = ((java.sql.Date) p.getDate()).toLocalDate();
	    		        } else {
	    		            purchaseDate = p.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();	
	    		        }
	    		        return purchaseDate.getMonthValue() == month && purchaseDate.getYear() == year;
	    		    })
	    		    .collect(Collectors.toList());
	    }
	}