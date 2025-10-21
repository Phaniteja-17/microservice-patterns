package com.wipro.InventoryService.service;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.InventoryService.exception.InventoryNotFoundException;
import com.wipro.InventoryService.model.Inventory;
import com.wipro.InventoryService.repository.InventoryRepository;

@Service
public class InventoryServiceClass {
	
	public static final Logger logger = LoggerFactory.getLogger(InventoryServiceClass.class);
	
	@Autowired
	private InventoryRepository inventoryRepository;
	
	// Add a new inventory
    public Inventory addInventory(Inventory inventory) {
        logger.info("Attempting to add inventory: {}", inventory);
        Inventory savedInventory = inventoryRepository.save(inventory);
        logger.info("Inventory added successfully: {}", savedInventory);
        return savedInventory;
    }
    
 // Delete a inventory by ID
    public void deleteInventory(Integer inventoryId) {
        if (!inventoryRepository.existsById(inventoryId)) {
            logger.error("Inventory with ID {} not found for deletion", inventoryId);
            throw new InventoryNotFoundException("Inventory with ID " + inventoryId + " not found");
        }

        logger.info("Attempting to delete inventory with ID: {}", inventoryId);
        inventoryRepository.deleteById(inventoryId);
        logger.info("Inventory with ID {} deleted successfully", inventoryId);
    }
    
 // Update inventory details
    public Inventory updateInventory(Integer inventoryId, Inventory newInventoryDetails) {
        logger.info("Attempting to update inventory with ID: {} with details: {}", inventoryId, newInventoryDetails);
        return inventoryRepository.findById(inventoryId)
                .map(inventory -> {
                	inventory.setProductId(newInventoryDetails.getProductId());
                	inventory.setQuantity(newInventoryDetails.getQuantity());
                	Inventory updatedInventory = inventoryRepository.save(inventory);
                    logger.info("Inventory with ID {} updated successfully", inventoryId);
                    return updatedInventory;
                })
                .orElseThrow(() -> {
                    logger.error("Inventory with ID {} not found for update", inventoryId);
                    return new InventoryNotFoundException("Inventory with ID " + inventoryId + " not found");
                });
    }
    
 // Search for a inventory by ID
    public Inventory searchInventory(Integer inventoryId) {
        logger.info("Searching for inventory with ID: {}", inventoryId);
        return inventoryRepository.findById(inventoryId)
                .orElseThrow(() -> {
                    logger.error("Inventory with ID {} not found", inventoryId);
                    return new InventoryNotFoundException("Inventory with ID " + inventoryId + " not found");
                });
    }
    
 // Get all products
    public List<Inventory> getAllInventory() {
        logger.info("Fetching all inventories");
        return inventoryRepository.findAll();
    }
    
 // Patch update of product details
    public Inventory patchInventory(Integer inventoryId, Map<String, Object> updates) {
        logger.info("Attempting to patch update to inventory with ID: {} with details: {}", inventoryId, updates);
        return inventoryRepository.findById(inventoryId)
                .map(inventory -> {
                    if (updates.containsKey("productId")) {
                    	inventory.setProductId((int) updates.get("productId"));
                    }
                    if (updates.containsKey("quantity")) {
                    	inventory.setQuantity((int) updates.get("quantity"));
                    }
                    
                    Inventory updatedInventory = inventoryRepository.save(inventory);
                    logger.info("Inventory with ID {} patch updated successfully", inventoryId);
                    return updatedInventory;
                })
                .orElseThrow(() -> {
                    logger.error("Inventory with ID {} not found for patch update", inventoryId);
                    return new InventoryNotFoundException("Inventory with ID " + inventoryId + " not found");
                });
    }

}
