package com.project.TurfBookingManagement.service;


import com.project.TurfBookingManagement.model.Customer;
import com.project.TurfBookingManagement.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    CustomerRepository customerRepository;
    public List<Customer> getAllCustomer() {
        return customerRepository.findAll();
    }

    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    public Customer updateEmployee(long id,Customer customer) {
        Customer existingCustomer=customerRepository.findById(id).orElseThrow(()->new RuntimeException("Customer not Found"));
        existingCustomer.setFirstName(customer.getFirstName());
        existingCustomer.setLastName(customer.getLastName());
        existingCustomer.setEmail(customer.getEmail());

        return customerRepository.save(existingCustomer);
    }

    public Customer getCustomerByid(long id) {
        return customerRepository.findById(id).orElse(null);
    }
    public  void  deleteCusomer(long id){
        customerRepository.deleteById(id);
    }
}
