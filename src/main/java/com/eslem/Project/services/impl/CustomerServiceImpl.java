package com.eslem.Project.services.impl;

import com.eslem.Project.Entities.Customers;
import com.eslem.Project.repository.CustomerRepository;
import com.eslem.Project.services.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional; // Bunu eklemeyi unutma
import java.util.List;

@Service
public class CustomerServiceImpl implements ICustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customers saveCustomers(Customers customers){
        return customerRepository.save(customers);
    }

    @Override
    public List<Customers> getAllCustomers() {
        return customerRepository.findAll();
    }

    // HATALI OLAN İLK BOŞ METODU SİLDİM.

    @Override
    public void deleteCustomers(Integer id) {
        // getCustomersById metodunu aşağıda düzelttim, artık Customers dönüyor.
        Customers dbCustomers = getCustomersById(id);

        if(dbCustomers != null){
            customerRepository.delete(dbCustomers);
        }
    }

    @Override
    public Customers updateCustomers(Integer id, Customers updateCustomers) {
        Customers dbCustomers = getCustomersById(id);
        if(dbCustomers !=null){
            dbCustomers.setFirstName(updateCustomers.getFirstName());
            dbCustomers.setLastName(updateCustomers.getLastName());
            dbCustomers.setMail(updateCustomers.getMail());
            dbCustomers.setPhoneNumber(updateCustomers.getPhoneNumber());
           return customerRepository.save(dbCustomers);
        }
        return null;
    }

    // BURAYI DÜZELTTİM: void yerine Customers dönmeli ve veritabanından veri çekmeli
    public Customers getCustomersById(Integer id) {
        // findById Optional döner, eğer bulamazsa null döndür diyoruz.
        return customerRepository.findById(id).orElse(null);
    }
}