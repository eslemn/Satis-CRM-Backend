package com.eslem.Project.services;

import com.eslem.Project.Entities.Customers;

import java.util.List;

public interface ICustomerService {
    public Customers saveCustomers(Customers customers);
    public List<Customers> getAllCustomers();

    public void deleteCustomers(Integer id);
    public Customers updateCustomers(Integer id , Customers updateCustomers);
}
