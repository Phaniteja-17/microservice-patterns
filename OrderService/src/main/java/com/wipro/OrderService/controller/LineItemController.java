package com.wipro.OrderService.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.OrderService.model.LineItem;
import com.wipro.OrderService.service.LineItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/order/lineitems")
public class LineItemController {

    private static final Logger logger = LoggerFactory.getLogger(LineItemController.class);

    @Autowired
    private LineItemService lineItemService;

    @PostMapping("/add")
    public ResponseEntity<LineItem> createLineItem(@Valid @RequestBody LineItem lineItem) {
        logger.info("Request to create line item: {}", lineItem);
        LineItem createdLineItem = lineItemService.createLineItem(lineItem);
        return new ResponseEntity<>(createdLineItem, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LineItem> getLineItemById(@PathVariable("id") Integer itemId) {
        logger.info("Request to get line item with ID: {}", itemId);
        LineItem lineItem = lineItemService.getLineItemById(itemId);
        return new ResponseEntity<>(lineItem, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<LineItem> updateLineItem(@PathVariable("id") Integer itemId, @Valid @RequestBody LineItem updatedLineItem) {
        logger.info("Request to update line item with ID: {}", itemId);
        LineItem lineItem = lineItemService.updateLineItem(itemId, updatedLineItem);
        return new ResponseEntity<>(lineItem, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteLineItem(@PathVariable("id") Integer itemId) {
        logger.info("Request to delete line item with ID: {}", itemId);
        lineItemService.deleteLineItem(itemId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
