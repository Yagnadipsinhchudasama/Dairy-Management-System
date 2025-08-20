package com.example.DairyManagement.Dairy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.DairyManagement.entity.Customer;
import com.example.DairyManagement.service.CustomerService;


@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerservice;
    
    @Autowired
    public CustomerController(CustomerService customerservice) {
        this.customerservice = customerservice;
    }
    
    @GetMapping("/all")
    public List<Customer> findAllCustomers() {
        return customerservice.findAll();
    }

    @GetMapping("/find/{id}")
    public Customer findById(@PathVariable int id) {
        return customerservice.findById(id);
    }

    @PostMapping("/save")
    public void saveCustomer(@RequestBody Customer theCustomer) {
        customerservice.save(theCustomer);
    }

    @PutMapping("/update")
    public void updateCustomer(@RequestBody Customer theCustomer) {
        customerservice.update(theCustomer);
    }

    @GetMapping("/find/name/{name}")
    public Customer findByName(@PathVariable String name) {	
        return customerservice.findByName(name);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteCustomer(@PathVariable int id) {
        customerservice.deleteById(id);
    }
}
