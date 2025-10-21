package com.wipro.OrderService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.OrderService.model.LineItem;

public interface LineItemRepository extends JpaRepository<LineItem, Integer>{

}
