package com.example.DairyManagement.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.example.DairyManagement.dao.CustomerRepository;
import com.example.DairyManagement.dao.MilkSellRepository;
import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.MilkPurchase;
import com.example.DairyManagement.entity.MilkSell;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MilkSellServiceImpl implements MilkSellService {
    private final MilkSellRepository milkSellRepository;
    private final CustomerRepository customerRepository;
    private final CustomerMonthlyStatementService customerMonthlyStatementService;

    @Autowired
    public MilkSellServiceImpl(MilkSellRepository milkSellRepository,CustomerRepository customerRepository,CustomerMonthlyStatementService customerMonthlyStatementService) {
    	this.customerRepository=customerRepository;
        this.milkSellRepository = milkSellRepository;	
        this.customerMonthlyStatementService=customerMonthlyStatementService;
    }

    @Override
    public void save(MilkSell themp) {
        themp.calculatetotal();
        milkSellRepository.save(themp);
        generatestatement(themp);
    }

    @Override
    public List<MilkSell> findAllTransaction() {
        return milkSellRepository.findAll();
    }	

    @Override
    public List<MilkSell> findForCustomer(int id){
    	Customer theCustomer = customerRepository.findById(id);
        return milkSellRepository.findByCustomer(theCustomer);
    }

    @Override
    public void update(MilkSell themp) {
        if (milkSellRepository.existsById(themp.getId())) {
        	themp.calculatetotal();
            milkSellRepository.save(themp);
            generatestatement(themp);
           } 
        else {
            throw new RuntimeException("Milk sell transaction not found");
        }
    }

    @Override
    public void deleteTransaction(int id) {
        milkSellRepository.deleteById(id);
    }

    @Override
    public void deleteTransactionForCustomer(int id) {
    	Customer theCustomer = customerRepository.findById(id);
        milkSellRepository.deleteByCustomer(theCustomer);
    }

	@Override
	public List<MilkSell> findByCustomerAndMonthAndYear(int id, int month,int year) {
		Customer cust = customerRepository.findById(id);
		List<MilkSell> themp= milkSellRepository.findByCustomer(cust);	
		return themp.stream()
			    .filter(p -> {
			        LocalDate purchaseDate =((java.sql.Date) p.getDate()).toLocalDate();
			        return purchaseDate.getMonthValue() == month && purchaseDate.getYear() == year;
			    })
			    .collect(Collectors.toList());	
	}

	@Override
	public List<MilkSell> findByType(String type) {
		return milkSellRepository.findByMilkType(type);
	}	

	@Override
	public List<MilkSell> findForToday() {	
		Date d = new Date();
		return milkSellRepository.findByDate(d);
	}
	public void generatestatement(MilkSell themp)
	{
		  Date date = themp.getDate();
		  LocalDate localDate = ((java.sql.Date)date).toLocalDate();
          int month = localDate.getMonthValue();
          int year = localDate.getYear();	
          customerMonthlyStatementService.saveOrUpdate(themp.getCustomer(), month, year);
	}
}
