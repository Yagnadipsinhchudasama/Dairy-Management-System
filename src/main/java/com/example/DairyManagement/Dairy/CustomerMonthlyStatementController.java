package com.example.DairyManagement.Dairy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.entity.CustomerMonthlyStatement;
import com.example.DairyManagement.service.CustomerMonthlyStatementService;

@RestController
@RequestMapping("/cms")
public class CustomerMonthlyStatementController {
    private final CustomerMonthlyStatementService statementService;
    
    @Autowired
    public CustomerMonthlyStatementController(CustomerMonthlyStatementService statementService) {
        this.statementService = statementService;
    }
   
    @GetMapping("/all")
    public List<CustomerMonthlyStatement> findAllStatements() {
        return statementService.findAll();
    }

    @GetMapping("/customer/{id}")
    public List<CustomerMonthlyStatement> findForCustomer(@PathVariable int  id) {
        return statementService.findForCustomer(id);
    }

    @GetMapping("/customer/{id}/{month}")
    public CustomerMonthlyStatement findForCustomerByMonth(@PathVariable int month, @PathVariable int id) {
        return statementService.findForCustomerByMonthAndYear(id,month,0);
    }
    
    @DeleteMapping("/delete/{id}")
    public void deleteTransactionForCustomer(@PathVariable int  id) {
        statementService.deleteTransactionForCustomer(id);
    }
    
    @DeleteMapping("/delete/{id}/{year}")
    public void deleteTransactionForCustomerAndYear(@PathVariable int  id,@PathVariable int year) {
        statementService.deleteTransactionForCustomerByYear(id,year);
    }
}
