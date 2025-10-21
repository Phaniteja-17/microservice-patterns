package com.wipro.OrderService.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.OrderService.exception.LineItemNotFoundException;
import com.wipro.OrderService.model.LineItem;
import com.wipro.OrderService.repository.LineItemRepository;

@Service
public class LineItemService {

    private static final Logger logger = LoggerFactory.getLogger(LineItemService.class);

    @Autowired
    private LineItemRepository lineItemRepository;

    public LineItem createLineItem(LineItem lineItem) {
        logger.info("Creating a new line item");
        try {
            return lineItemRepository.save(lineItem);
        } catch (Exception e) {
            logger.error("Error creating line item: {}", e.getMessage());
            throw new RuntimeException("Error creating line item", e);
        }
    }

    public LineItem getLineItemById(Integer itemId) {
        logger.info("Fetching line item with ID: {}", itemId);
        return lineItemRepository.findById(itemId)
                .orElseThrow(() -> {
                    logger.error("Line item not found with ID: {}", itemId);
                    return new LineItemNotFoundException("Line item not found with ID: " + itemId);
                });
    }

    public LineItem updateLineItem(Integer itemId, LineItem updatedLineItem) {
        logger.info("Updating line item with ID: {}", itemId);
        if (!lineItemRepository.existsById(itemId)) {
            logger.error("Line item not found with ID: {}", itemId);
            throw new LineItemNotFoundException("Line item not found with ID: " + itemId);
        }
        try {
            updatedLineItem.setItemId(itemId); // Ensure the ID is set for the update
            return lineItemRepository.save(updatedLineItem);
        } catch (Exception e) {
            logger.error("Error updating line item: {}", e.getMessage());
            throw new RuntimeException("Error updating line item", e);
        }
    }

    public void deleteLineItem(Integer itemId) {
        logger.info("Deleting line item with ID: {}", itemId);
        if (!lineItemRepository.existsById(itemId)) {
            logger.error("Line item not found with ID: {}", itemId);
            throw new LineItemNotFoundException("Line item not found with ID: " + itemId);
        }
        try {
            lineItemRepository.deleteById(itemId);
        } catch (Exception e) {
            logger.error("Error deleting line item: {}", e.getMessage());
            throw new RuntimeException("Error deleting line item", e);
        }
    }
}
