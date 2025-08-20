package com.example.DairyManagement.Dairy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.MilkPurchase;
import com.example.DairyManagement.entity.MilkSell;
import com.example.DairyManagement.service.MilkPurchaseService;
import com.example.DairyManagement.service.MilkSellService;

@RestController
@RequestMapping("/milksell")
public class MilkSellController {
    private final MilkSellService milkSellService;
    
    @Autowired
    public MilkSellController(MilkSellService milkSellService) {
        this.milkSellService = milkSellService;
    }

    @PostMapping("/save")
    public String saveMilkSell(@RequestBody MilkSell milkSell) {
        milkSellService.save(milkSell);
        return "record added successfully";
    }

    @GetMapping("/all")
    public List<MilkSell> findAllTransactions() {
        return milkSellService.findAllTransaction();
    }

    @GetMapping("/find/customer/{id}")
    public List<MilkSell> findForCustomer(@PathVariable int id) {
        return milkSellService.findForCustomer(id);	
    }
    
    @GetMapping("/find/{id}/{month}")
    public List<MilkSell> findAllByCustomerAndMonth(@PathVariable int id,@PathVariable int month)
    {
    	int year = LocalDate.now().getYear();
    	return milkSellService.findByCustomerAndMonthAndYear(id,month,year);
    }
    
    @GetMapping("/bytype/{milktype}")
    public List<MilkSell> findBymilktype(@PathVariable String milktype){
    	return milkSellService.findByType(milktype);	
    }
    
    @GetMapping("/find/today")
    public List<MilkSell> findForToday()
    {
    	return milkSellService.findForToday();
    }
    
    @PutMapping("/update")
    public String updateMilkSell(@RequestBody MilkSell milkSell) {
        milkSellService.update(milkSell);
        return "record updated successfully!!";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransaction(@PathVariable int id) {
        milkSellService.deleteTransaction(id);
        return "Transaction deleted successfully!!";
    }	

    @DeleteMapping("/delete/customer/{id}")
    public String deleteTransactionForCustomer(@PathVariable int id) {
        milkSellService.deleteTransactionForCustomer(id);
        return "Transaction deleted successfully!!";
    }
}
