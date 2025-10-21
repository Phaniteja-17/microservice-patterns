package com.wipro.CustomerService.service;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.CustomerService.exception.CustomerNotFoundException;
import com.wipro.CustomerService.model.Customer;
import com.wipro.CustomerService.model.CustomerAddress;
import com.wipro.CustomerService.repository.CustomerRepository;

import jakarta.validation.constraints.NotNull;

@Service
public class CustomerServiceClass {

    private static final Logger logger = LoggerFactory.getLogger(CustomerServiceClass.class);

    @Autowired
    private CustomerRepository customerRepository;

    // Add a new customer
    public Customer addCustomer(Customer customer) {
        logger.info("Attempting to add customer: {}", customer);
        Customer savedCustomer = customerRepository.save(customer);
        logger.info("Customer added successfully: {}", savedCustomer);
        return savedCustomer;
    }

    // Delete a customer
    public void deleteCustomer(Integer customerId) {
        if (!customerRepository.existsById(customerId)) {
            logger.error("Customer with ID {} not found for deletion", customerId);
            throw new CustomerNotFoundException("Customer with ID " + customerId + " not found");
        }

        logger.info("Attempting to delete customer with ID: {}", customerId);
        customerRepository.deleteById(customerId);
        logger.info("Customer with ID {} deleted successfully", customerId);
    }

    // Update customer details
    public Customer updateCustomer(Integer customerId, Customer newCustomerDetails) {
        logger.info("Attempting to update customer with ID: {} with details: {}", customerId, newCustomerDetails);
        return customerRepository.findById(customerId)
                .map(customer -> {
                    customer.setCustomerName(newCustomerDetails.getCustomerName());
                    customer.setCustomerEmail(newCustomerDetails.getCustomerEmail());
                    customer.setCustomerBillingAddress(newCustomerDetails.getCustomerBillingAddress());
                    customer.setCustomerShippingAddress(newCustomerDetails.getCustomerShippingAddress());
                    Customer updatedCustomer = customerRepository.save(customer);
                    logger.info("Customer with ID {} updated successfully", customerId);
                    return updatedCustomer;
                })
                .orElseThrow(() -> {
                    logger.error("Customer with ID {} not found for update", customerId);
                    return new CustomerNotFoundException("Customer with ID " + customerId + " not found");
                });
    }

    // Search for a customer
    public Customer searchCustomer(Integer customerId) {
        logger.info("Searching for customer with ID: {}", customerId);
        return customerRepository.findById(customerId)
                .orElseThrow(() -> {
                    logger.error("Customer with ID {} not found", customerId);
                    return new CustomerNotFoundException("Customer with ID " + customerId + " not found");
                });
    }

    // Add or update customer billing address
    public Customer updateCustomerBillingAddress(Integer customerId, CustomerAddress newBillingAddress) {
        logger.info("Attempting to update billing address for customer with ID: {}", customerId);
        return customerRepository.findById(customerId)
                .map(customer -> {
                    customer.setCustomerBillingAddress(newBillingAddress);
                    Customer updatedCustomer = customerRepository.save(customer);
                    logger.info("Billing address for customer with ID {} updated successfully", customerId);
                    return updatedCustomer;
                })
                .orElseThrow(() -> {
                    logger.error("Customer with ID {} not found for billing address update", customerId);
                    return new CustomerNotFoundException("Customer with ID " + customerId + " not found");
                });
    }

    // Add or update customer shipping address
    public Customer updateCustomerShippingAddress(Integer customerId, CustomerAddress newShippingAddress) {
        logger.info("Attempting to update shipping address for customer with ID: {}", customerId);
        return customerRepository.findById(customerId)
                .map(customer -> {
                    customer.setCustomerShippingAddress(newShippingAddress);
                    Customer updatedCustomer = customerRepository.save(customer);
                    logger.info("Shipping address for customer with ID {} updated successfully", customerId);
                    return updatedCustomer;
                })
                .orElseThrow(() -> {
                    logger.error("Customer with ID {} not found for shipping address update", customerId);
                    return new CustomerNotFoundException("Customer with ID " + customerId + " not found");
                });
    }

    // Delete customer billing address
    public Customer clearCustomerBillingAddress(Integer customerId) {
        logger.info("Attempting to clear billing address for customer with ID: {}", customerId);
        return customerRepository.findById(customerId)
                .map(customer -> {
                    customer.setCustomerBillingAddress(null);
                    Customer updatedCustomer = customerRepository.save(customer);
                    logger.info("Billing address for customer with ID {} cleared successfully", customerId);
                    return updatedCustomer;
                })
                .orElseThrow(() -> {
                    logger.error("Customer with ID {} not found for billing address clearing", customerId);
                    return new CustomerNotFoundException("Customer with ID " + customerId + " not found");
                });
    }

    // Delete customer shipping address
    public Customer clearCustomerShippingAddress(Integer customerId) {
        logger.info("Attempting to clear shipping address for customer with ID: {}", customerId);
        return customerRepository.findById(customerId)
                .map(customer -> {
                    customer.setCustomerShippingAddress(null);
                    Customer updatedCustomer = customerRepository.save(customer);
                    logger.info("Shipping address for customer with ID {} cleared successfully", customerId);
                    return updatedCustomer;
                })
                .orElseThrow(() -> {
                    logger.error("Customer with ID {} not found for shipping address clearing", customerId);
                    return new CustomerNotFoundException("Customer with ID " + customerId + " not found");
                });
    }

    public List<Customer> getAllCustomers() {
        logger.info("Fetching all customers");
        return customerRepository.findAll();
    }

	public Customer patchCustomer(@NotNull Integer customerId, Map<String, Object> updates) {
		logger.info("Attempting to patch update to customer with ID: {} with details: {}", customerId, updates);
        return customerRepository.findById(customerId)
                .map(customer -> {
                    if (updates.containsKey("customerName")) {
                    	customer.setCustomerName((String) updates.get("customerName"));
                    }
                    if (updates.containsKey("customerEmail")) {
                    	customer.setCustomerEmail((String) updates.get("customerEmail"));
                    }
                    if (updates.containsKey("customerBillingAddress")) {
                    	customer.setCustomerBillingAddress((CustomerAddress) updates.get("customerBillingAddress"));
                    }
                    if (updates.containsKey("customerShippingAddress")) {
                    	customer.setCustomerShippingAddress((CustomerAddress) updates.get("customerShippingAddress"));
                    }
                    Customer updatedCustomer = customerRepository.save(customer);
                    logger.info("Customer with ID {} patch updated successfully", customerId);
                    return updatedCustomer;
                })
                .orElseThrow(() -> {
                    logger.error("Customer with ID {} not found for patch update", customerId);
                    return new CustomerNotFoundException("Product with ID " + customerId + " not found");
                });
	}
}
