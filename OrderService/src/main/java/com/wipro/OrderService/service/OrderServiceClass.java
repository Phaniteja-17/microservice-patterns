package com.wipro.OrderService.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.OrderService.exception.OrderNotFoundException;
import com.wipro.OrderService.model.LineItem;
import com.wipro.OrderService.model.Order;
import com.wipro.OrderService.repository.LineItemRepository;
import com.wipro.OrderService.repository.OrderRepository;

@Service
public class OrderServiceClass {

    private static final Logger logger = LoggerFactory.getLogger(OrderServiceClass.class);

    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private LineItemRepository lineItemRepository;
    
    

    @Autowired
    private LineItemService lineItemService;

//    public Order createOrder(Order order) {
//        logger.info("Creating a new order");
//     // Ensure line items are managed
////        List<LineItem> managedLineItems = new ArrayList<>();
////        for (LineItem lineItem : order.getLineItems()) {
////            if (lineItem.getItemId() != null) {
////                // Try to find and reattach the detached line item
////                LineItem managedLineItem = lineItemRepository.findById(lineItem.getItemId())
////                        .orElseGet(() -> lineItemRepository.save(lineItem));
////                managedLineItems.add(managedLineItem);
////            } else {
////                // For new line items, just add them to the list
////                managedLineItems.add(lineItem);
////            }
////        }
////
////        // Set managed line items to the order
////        order.setLineItems(managedLineItems);
//
//        try {
//            return orderRepository.save(order);
//        } catch (Exception e) {
//            logger.error("Error creating order: {}", e.getMessage());
//            throw new RuntimeException("Error creating order", e);
//        }
//    }
    
    public Order createOrder(Order order) {
        logger.info("Creating a new order");

        // Ensure all line items are properly managed
        for (LineItem lineItem : order.getLineItems()) {
            if (lineItem.getItemId() != null) {
                // If line item has an ID, it might be detached; merge it
                lineItem = lineItemRepository.findById(lineItem.getItemId()).orElse(lineItem);
            }
            lineItem.setOrder(order);
        }

        try {
            return orderRepository.save(order);
        } catch (Exception e) {
            logger.error("Error creating order: {}", e.getMessage());
            throw new RuntimeException("Error creating order", e);
        }
    }

    public Order getOrderById(Integer orderId) {
        logger.info("Fetching order with ID: {}", orderId);
        return orderRepository.findById(orderId)
                .orElseThrow(() -> {
                    logger.error("Order not found with ID: {}", orderId);
                    return new OrderNotFoundException("Order not found with ID: " + orderId);
                });
    }

//    public Order updateOrder(Integer orderId, Order updatedOrder) {
//        logger.info("Updating order with ID: {}", orderId);
//        if (!orderRepository.existsById(orderId)) {
//            logger.error("Order not found with ID: {}", orderId);
//            throw new OrderNotFoundException("Order not found with ID: " + orderId);
//        }
//        // Maintain consistency by setting the existing line items to the updated order
//        Order existingOrder = getOrderById(orderId);
//        existingOrder.setLineItems(updatedOrder.getLineItems());
//        updatedOrder.getLineItems().forEach(lineItem -> lineItem.setOrder(existingOrder));
//
//        try {
//            return orderRepository.save(existingOrder);
//        } catch (Exception e) {
//            logger.error("Error updating order: {}", e.getMessage());
//            throw new RuntimeException("Error updating order", e);
//        }
//    }
    
    public Order updateOrder(Integer orderId, Order updatedOrder) {
        logger.info("Updating order with ID: {}", orderId);

        if (!orderRepository.existsById(orderId)) {
            logger.error("Order not found with ID: {}", orderId);
            throw new OrderNotFoundException("Order not found with ID: " + orderId);
        }

        // Retrieve existing order
        Order existingOrder = getOrderById(orderId);

        // Ensure all line items are properly managed
        for (LineItem lineItem : updatedOrder.getLineItems()) {
            if (lineItem.getItemId() != null) {
                // If line item has an ID, it might be detached; merge it
                lineItem = lineItemRepository.findById(lineItem.getItemId()).orElse(lineItem);
            }
            lineItem.setOrder(existingOrder);
        }

        existingOrder.setLineItems(updatedOrder.getLineItems());

        try {
            return orderRepository.save(existingOrder);
        } catch (Exception e) {
            logger.error("Error updating order: {}", e.getMessage());
            throw new RuntimeException("Error updating order", e);
        }
    }

    public void deleteOrder(Integer orderId) {
        logger.info("Deleting order with ID: {}", orderId);
        Order order = getOrderById(orderId);
        try {
            // Ensure all line items are also removed
            order.getLineItems().forEach(lineItem -> lineItemService.deleteLineItem(lineItem.getItemId()));
            orderRepository.deleteById(orderId);
        } catch (Exception e) {
            logger.error("Error deleting order: {}", e.getMessage());
            throw new RuntimeException("Error deleting order", e);
        }
    }
}
