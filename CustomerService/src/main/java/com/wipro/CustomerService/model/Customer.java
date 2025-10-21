package com.wipro.CustomerService.model;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Customer {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer customerId;
	
    @NotBlank(message = "Customer name is required")
	private String customerName;
	
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
	private String customerEmail;

	@Embedded
	@AttributeOverrides({
        @AttributeOverride(name = "doorNo", column = @Column(name = "billing_door_no")),
        @AttributeOverride(name = "streetName", column = @Column(name = "billing_street_name")),
        @AttributeOverride(name = "layout", column = @Column(name = "billing_layout")),
        @AttributeOverride(name = "city", column = @Column(name = "billing_city")),
        @AttributeOverride(name = "pincode", column = @Column(name = "billing_pincode"))
    })
	@Valid
	private com.wipro.CustomerService.model.CustomerAddress customerBillingAddress;
	
	@Embedded
	@AttributeOverrides({
        @AttributeOverride(name = "doorNo", column = @Column(name = "shipping_door_no")),
        @AttributeOverride(name = "streetName", column = @Column(name = "shipping_street_name")),
        @AttributeOverride(name = "layout", column = @Column(name = "shipping_layout")),
        @AttributeOverride(name = "city", column = @Column(name = "shipping_city")),
        @AttributeOverride(name = "pincode", column = @Column(name = "shipping_pincode"))
    })
	@Valid
	private com.wipro.CustomerService.model.CustomerAddress customerShippingAddress;
	
	public Customer() {
		super();
	}

	public Customer(String customerName,String customerEmail, com.wipro.CustomerService.model.CustomerAddress customerBillingAddress,
			com.wipro.CustomerService.model.CustomerAddress customerShippingAddress) {
		super();
		this.customerName = customerName;
		this.customerEmail = customerEmail;
		this.customerBillingAddress = customerBillingAddress;
		this.customerShippingAddress = customerShippingAddress;
	}

	
	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public com.wipro.CustomerService.model.CustomerAddress getCustomerBillingAddress() {
		return customerBillingAddress;
	}

	public void setCustomerBillingAddress(com.wipro.CustomerService.model.CustomerAddress customerBillingAddress) {
		this.customerBillingAddress = customerBillingAddress;
	}

	public com.wipro.CustomerService.model.CustomerAddress getCustomerShippingAddress() {
		return customerShippingAddress;
	}

	public void setCustomerShippingAddress(com.wipro.CustomerService.model.CustomerAddress customerShippingAddress) {
		this.customerShippingAddress = customerShippingAddress;
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", customerEmail="
				+ customerEmail + ", customerBillingAddress=" + customerBillingAddress + ", customerShippingAddress="
				+ customerShippingAddress + "]";
	}
	
}
