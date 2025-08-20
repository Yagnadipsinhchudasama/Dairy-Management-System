package com.example.DairyManagement.Dairy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.MilkPurchase;
import com.example.DairyManagement.service.CustomerService;
import com.example.DairyManagement.service.MilkPurchaseService;

@RestController
@RequestMapping("/milkpurchase")
public class MilkPurchaseController {	
    private final MilkPurchaseService milkPurchaseService;
    
    @Autowired
    public MilkPurchaseController(MilkPurchaseService milkPurchaseService) {
        this.milkPurchaseService = milkPurchaseService;
    }

    @PostMapping("/save")
    public void saveMilkPurchase(@RequestBody MilkPurchase milkPurchase) {
        milkPurchaseService.save(milkPurchase);
    }

    @GetMapping("/all")
    public List<MilkPurchase> findAllTransactions() {
        return milkPurchaseService.findAllTransaction();
    }

    @GetMapping("/find/{id}")
    public List<MilkPurchase> findForCustomer(@PathVariable int  id) {
        return milkPurchaseService.findForCustomer(id);
    }
    
    @GetMapping("/find/{id}/{month}")
    public List<MilkPurchase> findAllByCustomerAndMonth(@PathVariable int id,@PathVariable int month)
    {
    	int year = LocalDate.now().getYear();
    	return milkPurchaseService.findByCustomerAndMonthAndYear(id,month,year);
    }	
    
    @GetMapping("/find/today")
    public List<MilkPurchase> findForToday()
    {
    	return milkPurchaseService.findForToday();
    }
    
    @GetMapping("/find/bytype/{milktype}")
    public List<MilkPurchase> findBymilktype(@PathVariable String milktype){
    	System.out.println(milktype);
    	return milkPurchaseService.findBytype(milktype);	
    }
    @PutMapping("/update")	
    public void updateMilkPurchase(@RequestBody MilkPurchase milkPurchase) {
        milkPurchaseService.update(milkPurchase);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteTransaction(@PathVariable int id) {
        milkPurchaseService.deleteTransaction(id);
    }

    @DeleteMapping("/delete/customer")
    public void deleteTransactionForCustomer(@RequestBody Customer customer) {
        milkPurchaseService.deleteTransactionForCustomer(customer);
    }
}
