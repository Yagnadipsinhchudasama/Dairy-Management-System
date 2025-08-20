package com.example.DairyManagement.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.DairyManagement.dao.*;
import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.MilkPurchase;
import com.example.DairyManagement.entity.MilkSell;

@Service
public class MilkPurchaseServiceImpl implements MilkPurchaseService {
    private final MilkPurchaseRepository milkPurchaseRepository;
    private final CustomerService customerService;
    private final CustomerMonthlyStatementService customerMonthlyStatementService;

    @Autowired
    public MilkPurchaseServiceImpl(MilkPurchaseRepository milkPurchaseRepository,CustomerService customerService,
    	CustomerMonthlyStatementService customerMonthlyStatementService) {
        this.milkPurchaseRepository = milkPurchaseRepository;
        this.customerService=customerService;
        this.customerMonthlyStatementService=customerMonthlyStatementService;
    }

    @Override
    public void save(MilkPurchase themp) {
    	 Date currentDate = new Date();
    	 themp.setDate(currentDate);
    	 themp.calculatetotal();
	     milkPurchaseRepository.save(themp);
	     generatestatement(themp);
        }

    @Override
    public List<MilkPurchase> findAllTransaction() {
        return milkPurchaseRepository.findAll();
    }	

    @Override
    public List<MilkPurchase> findForCustomer(int id) {
    	Customer thecustomer = customerService.findById(id);
        return milkPurchaseRepository.findByCustomer(thecustomer);
    }

    @Override
    public void update(MilkPurchase themp) {
        if (milkPurchaseRepository.existsById(themp.getId())) {
        	themp.calculatetotal();
            milkPurchaseRepository.save(themp);
            generatestatement(themp);
            } else {
            throw new RuntimeException("Milk purchase transaction not found");
        }
    }

    @Override
    public void deleteTransaction(int id) {
        if (milkPurchaseRepository.existsById(id)) {
            milkPurchaseRepository.deleteById(id);
        } else {
            throw new RuntimeException("Milk purchase transaction not found");
        }
    }

    @Override
    public void deleteTransactionForCustomer(Customer theCustomer) {
        milkPurchaseRepository.deleteByCustomer(theCustomer);
    }

	@Override
	public List<MilkPurchase> findByCustomerAndMonthAndYear(int id, int month,int year) {
		Customer cust = customerService.findById(id);
		List<MilkPurchase> themp= milkPurchaseRepository.findByCustomer(cust);
		return themp.stream()
			    .filter(p -> {
			        LocalDate purchaseDate = ((java.sql.Date) p.getDate()).toLocalDate(); 
			        return purchaseDate.getMonthValue() == month && purchaseDate.getYear() == year;	
			    })
			    .collect(Collectors.toList());			
	}

	@Override
	public List<MilkPurchase> findBytype(String type) {
		return milkPurchaseRepository.findByMilkType(type);
	}

	@Override
	public List<MilkPurchase> findForToday() {
		Date d1 = new Date();
		return milkPurchaseRepository.findByDate(d1);
	}
	public void generatestatement(MilkPurchase themp)
	{
		  Date date = themp.getDate();
		  LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
          int month = localDate.getMonthValue();
          int year = localDate.getYear();	
          customerMonthlyStatementService.saveOrUpdate(themp.getCustomer(), month, year);
	}
}
