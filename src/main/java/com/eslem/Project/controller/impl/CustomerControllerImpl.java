package com.eslem.Project.controller.impl;

import com.eslem.Project.Entities.Customers;
import com.eslem.Project.controller.ICustomerController;
import com.eslem.Project.services.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/customers")

public class CustomerControllerImpl implements ICustomerController {
    @Autowired
    private ICustomerService customerService;

    @PostMapping(path = "/save")
    @Override
    public Customers saveCustomers(@RequestBody Customers customers){
        return customerService.saveCustomers(customers);
    }

    @GetMapping(path = "/list")
    @Override
    public List<Customers> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @Override
    public Customers getCustomersById(Integer id) {
        return null;
    }

    @DeleteMapping(path = "/delete/{id}")
    @Override
    public void deleteCustomers(@PathVariable(name = "id") Integer id) {
        customerService.deleteCustomers(id);
    }


    @PutMapping(path = "/update/{id}")
    @Override

    public Customers updateCustomers(@PathVariable(name = "id") Integer id,@RequestBody Customers updateCustomers){
        return customerService.updateCustomers(id,updateCustomers);
    }
}
