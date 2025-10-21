package com.wipro.CustomerService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.CustomerService.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Integer>{

}
