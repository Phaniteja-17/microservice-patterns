package com.wipro.CustomerService.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Embeddable
public class CustomerAddress {
	
	@Digits(integer = 6, fraction = 0, message = "Door number must be a valid integer")
    @Min(value = 1, message = "Door number must be greater than 0")
	@NotNull(message = "Door number is required")
	@Column(name = "door_no")
	private Integer doorNo;
	
	@NotBlank(message = "Street name is required")
	@Column(name = "street_name")
	private String streetName;
	
	@NotBlank(message = "layout is required")
	@Column(name="layout")
	private String layout;
	
	@NotBlank(message = "City is required")
	@Column(name="city")
	private String city;
	
	@Digits(integer = 6, fraction = 0, message = "Door number must be a valid integer")
	@NotNull(message = "Pincode is required")
	@Column(name="pincode")
	private Integer pincode;

	public CustomerAddress() {
		super();
	}

	public CustomerAddress(Integer doorNo, String streetName, String layout, String city, Integer pincode) {
		super();
		this.doorNo = doorNo;
		this.streetName = streetName;
		this.layout = layout;
		this.city = city;
		this.pincode = pincode;
	}

	public int getDoorNo() {
		return doorNo;
	}

	public void setDoorNo(Integer doorNo) {
		this.doorNo = doorNo;
	}

	public String getStreetName() {
		return streetName;
	}

	public void setStreetName(String streetName) {
		this.streetName = streetName;
	}

	public String getLayout() {
		return layout;
	}

	public void setLayout(String layout) {
		this.layout = layout;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(Integer pincode) {
		this.pincode = pincode;
	}

	@Override
	public String toString() {
		return "CustomerAddress [doorNo=" + doorNo + ", streetName=" + streetName + ", layout=" + layout + ", city="
				+ city + ", pincode=" + pincode + "]";
	}
	
}
