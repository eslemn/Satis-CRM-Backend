package com.eslem.Project.controller;

import com.eslem.Project.Entities.Customers;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ICustomerController {
    @PostMapping(path = "/save")
    Customers saveCustomers(@RequestBody Customers customers);

    public List<Customers>getAllCustomers();
    public Customers getCustomersById(Integer id);
    public void deleteCustomers(Integer id);
    public Customers updateCustomers(Integer id,Customers updateCustomers);
}
