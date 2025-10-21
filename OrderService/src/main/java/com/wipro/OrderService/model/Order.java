package com.wipro.OrderService.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;

@Entity
@Table(name = "user_order")
public class Order {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderId;
    
	
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @NotEmpty(message = "Order must contain at least one line item")
    private List<LineItem> lineItems = new ArrayList<>();
    
    public Order() {
        // Default constructor
    }

    public Order(List<LineItem> lineItems) {
        this.lineItems = lineItems;
        for (LineItem item : lineItems) {
            item.setOrder(this);
        }
    }

    public Integer getOrderId() {
		return orderId;
	}

	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	public List<LineItem> getLineItems() {
        return lineItems;
    }

    public void setLineItems(List<LineItem> lineItems) {
        this.lineItems.clear();
        if (lineItems != null) {
            this.lineItems.addAll(lineItems);
            for (LineItem item : lineItems) {
                item.setOrder(this);
            }
        }
    }

    public void addLineItem(LineItem lineItem) {
        lineItems.add(lineItem);
        lineItem.setOrder(this);
    }

    public void removeLineItem(LineItem lineItem) {
        lineItems.remove(lineItem);
        lineItem.setOrder(null);
    }

    @Override
    public String toString() {
        return "Order [orderId=" + orderId + ", lineItems=" + lineItems + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order cart = (Order) o;
        return Objects.equals(orderId, cart.orderId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId);
    }

}
