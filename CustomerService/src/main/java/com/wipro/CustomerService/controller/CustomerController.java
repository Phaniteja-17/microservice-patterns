package com.wipro.CustomerService.controller;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.CustomerService.model.Customer;
import com.wipro.CustomerService.model.CustomerAddress;
import com.wipro.CustomerService.service.CustomerServiceClass;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);

    @Autowired
    private CustomerServiceClass customerService;

    @PostMapping("/add")
    public ResponseEntity<Customer> addCustomer(@Valid @RequestBody Customer customer) {
//        if (result.hasErrors()) {
//            logger.error("Validation failed for customer: {}", customer);
//            // Validation errors will be handled globally
//            throw new RuntimeException("Validation failed");
//        }
        logger.info("Adding customer: {}", customer);
        Customer createdCustomer = customerService.addCustomer(customer);
        logger.info("Customer added successfully: {}", createdCustomer);
        return new ResponseEntity<>(createdCustomer, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        logger.info("Fetching all customers");
        List<Customer> customers = customerService.getAllCustomers();
        logger.info("Found {} customers", customers.size());
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Integer customerId) {
        logger.info("Attempting to delete customer with ID: {}", customerId);
        customerService.deleteCustomer(customerId);
        logger.info("Customer with ID {} deleted successfully", customerId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/update/{customerId}")
    public ResponseEntity<?> updateCustomer(
            @PathVariable Integer customerId, @Valid @RequestBody Customer newCustomerDetails) {
//        if (result.hasErrors()) {
//            logger.error("Validation failed for customer update: {}", newCustomerDetails);
//            // Validation errors will be handled globally
//            throw new RuntimeException("Validation failed");
//        }
        logger.info("Updating customer with ID: {} with details: {}", customerId, newCustomerDetails);
        Customer updatedCustomer = customerService.updateCustomer(customerId, newCustomerDetails);
        logger.info("Customer with ID {} updated successfully", customerId);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<Customer> searchCustomer(@PathVariable Integer customerId) {
        logger.info("Searching for customer with ID: {}", customerId);
        Customer customer = customerService.searchCustomer(customerId);
        logger.info("Customer with ID {} found: {}", customerId, customer);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }

    @PutMapping("/update/{customerId}/billing-address")
    public ResponseEntity<?> updateCustomerBillingAddress(
            @PathVariable Integer customerId, @Valid @RequestBody CustomerAddress newBillingAddress) {
//        if (result.hasErrors()) {
//            logger.error("Validation failed for billing address update: {}", newBillingAddress);
//            // Validation errors will be handled globally
//            throw new RuntimeException("Validation failed");
//        }
        logger.info("Updating billing address for customer with ID: {} with details: {}", customerId, newBillingAddress);
        Customer updatedCustomer = customerService.updateCustomerBillingAddress(customerId, newBillingAddress);
        logger.info("Billing address for customer with ID {} updated successfully", customerId);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }

    @PutMapping("/update/{customerId}/shipping-address")
    public ResponseEntity<?> updateCustomerShippingAddress(
            @PathVariable Integer customerId, @Valid @RequestBody CustomerAddress newShippingAddress) {
//        if (result.hasErrors()) {
//            logger.error("Validation failed for shipping address update: {}", newShippingAddress);
//            // Validation errors will be handled globally
//            throw new RuntimeException("Validation failed");
//        }
        logger.info("Updating shipping address for customer with ID: {} with details: {}", customerId, newShippingAddress);
        Customer updatedCustomer = customerService.updateCustomerShippingAddress(customerId, newShippingAddress);
        logger.info("Shipping address for customer with ID {} updated successfully", customerId);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }

    @DeleteMapping("/update/{customerId}/billing-address/clear")
    public ResponseEntity<Customer> clearCustomerBillingAddress(@PathVariable Integer customerId) {
        logger.info("Clearing billing address for customer with ID: {}", customerId);
        Customer updatedCustomer = customerService.clearCustomerBillingAddress(customerId);
        logger.info("Billing address for customer with ID {} cleared successfully", customerId);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }

    @DeleteMapping("/update/{customerId}/shipping-address/clear")
    public ResponseEntity<Customer> clearCustomerShippingAddress(@PathVariable Integer customerId) {
        logger.info("Clearing shipping address for customer with ID: {}", customerId);
        Customer updatedCustomer = customerService.clearCustomerShippingAddress(customerId);
        logger.info("Shipping address for customer with ID {} cleared successfully", customerId);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }
    
    @PatchMapping("/patchupdate/{customerId}")
    public ResponseEntity<Customer> patchProduct(
            @PathVariable @NotNull Integer customerId, @RequestBody Map<String, Object> updates) {
        logger.info("Attempting to patch update to customer with ID: {} with details: {}", customerId, updates);
        Customer updatedProduct = customerService.patchCustomer(customerId, updates);
        logger.info("Customer with ID {} patch updated successfully", customerId);
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }
}
