package com.wipro.InventoryService.controller;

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

import com.wipro.InventoryService.model.Inventory;
import com.wipro.InventoryService.service.InventoryServiceClass;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private static final Logger logger = LoggerFactory.getLogger(InventoryController.class);

    @Autowired
    private InventoryServiceClass inventoryService;
    
    @PostMapping("/add")
    public ResponseEntity<Inventory> addInventory(@Valid @RequestBody Inventory inventory) {
//        if (result.hasErrors()) {
//            logger.error("Validation failed for inventory: {}", inventory);
//            // Validation errors will be handled globally
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
        logger.info("Adding inventory: {}", inventory);
        Inventory createdInventory = inventoryService.addInventory(inventory);
        logger.info("Inventory added successfully: {}", createdInventory);
        return new ResponseEntity<>(createdInventory, HttpStatus.CREATED);
    }
    
    @DeleteMapping("/delete/{inventoryId}")
    public ResponseEntity<Void> deleteInventory(@PathVariable @NotNull Integer inventoryId) {
        logger.info("Attempting to delete inventory with ID: {}", inventoryId);
        inventoryService.deleteInventory(inventoryId);
        logger.info("Inventory with ID {} deleted successfully", inventoryId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    
    @PutMapping("/update/{inventoryId}")
    public ResponseEntity<Inventory> updateInventory(
            @PathVariable @NotNull Integer inventoryId, @Valid @RequestBody Inventory newInventoryDetails) {
//        if (result.hasErrors()) {
//            logger.error("Validation failed for inventory update: {}", newInventoryDetails);
//            // Validation errors will be handled globally
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
        logger.info("Updating inventory with ID: {} with details: {}", inventoryId, newInventoryDetails);
        Inventory updatedInventory = inventoryService.updateInventory(inventoryId, newInventoryDetails);
        logger.info("Inventory with ID {} updated successfully", inventoryId);
        return new ResponseEntity<>(updatedInventory, HttpStatus.OK);
    }
    
    @GetMapping("/{inventoryId}")
    public ResponseEntity<Inventory> searchInventory(@PathVariable @NotNull Integer inventoryId) {
        logger.info("Searching for inventory with ID: {}", inventoryId);
        Inventory inventory = inventoryService.searchInventory(inventoryId);
        logger.info("Inventory with ID {} found: {}", inventoryId, inventory);
        return new ResponseEntity<>(inventory, HttpStatus.OK);
    }
    
    @GetMapping
    public ResponseEntity<List<Inventory>> getAllInventory() {
        logger.info("Fetching all inventory");
        List<Inventory> inventory = inventoryService.getAllInventory();
        logger.info("Found {} inventory", inventory.size());
        return new ResponseEntity<>(inventory, HttpStatus.OK);
    }
    
    @PatchMapping("/patchupdate/{inventoryId}")
    public ResponseEntity<Inventory> patchInventory(
            @PathVariable @NotNull Integer inventoryId, @RequestBody Map<String, Object> updates) {
        logger.info("Attempting to patch update to inventory with ID: {} with details: {}", inventoryId, updates);
        Inventory updatedInventory = inventoryService.patchInventory(inventoryId, updates);
        logger.info("Inventory with ID {} patch updated successfully", inventoryId);
        return new ResponseEntity<>(updatedInventory, HttpStatus.OK);
    }
    

}
