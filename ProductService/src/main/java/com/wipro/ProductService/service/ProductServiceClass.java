package com.wipro.ProductService.service;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.ProductService.exception.ProductNotFoundException;
import com.wipro.ProductService.model.Product;
import com.wipro.ProductService.repository.ProductRepository;

@Service
public class ProductServiceClass {

    private static final Logger logger = LoggerFactory.getLogger(ProductServiceClass.class);

    @Autowired
    private ProductRepository productRepository;

   /* // Add a new product
    public Product addProduct(Product product) {
        logger.info("Attempting to add product: {}", product);
        Product savedProduct = productRepository.save(product);
        logger.info("Product added successfully: {}", savedProduct);
        return savedProduct;
    }*/
 // Add a new customer
   /* public Product addProduct(Product product) {
        logger.info("Attempting to add Product: {}", product);
        Product savedProduct = productRepository.save(product);
        logger.info("Product added successfully: {}", savedProduct);
        return savedProduct;
    }*/
    public Product addProduct(Product product) {
		return productRepository.save(product);
	}

    // Delete a product by ID
    public void deleteProduct(Integer productId) {
        if (!productRepository.existsById(productId)) {
            logger.error("Product with ID {} not found for deletion", productId);
            throw new ProductNotFoundException("Product with ID " + productId + " not found");
        }

        logger.info("Attempting to delete product with ID: {}", productId);
        productRepository.deleteById(productId);
        logger.info("Product with ID {} deleted successfully", productId);
    }

    // Update product details
    public Product updateProduct(Integer productId, Product newProductDetails) {
        logger.info("Attempting to update product with ID: {} with details: {}", productId, newProductDetails);
        return productRepository.findById(productId)
                .map(product -> {
                    product.setProductName(newProductDetails.getProductName());
                    product.setProductDescription(newProductDetails.getProductDescription());
                    product.setProductPrice(newProductDetails.getProductPrice());
                    Product updatedProduct = productRepository.save(product);
                    logger.info("Product with ID {} updated successfully", productId);
                    return updatedProduct;
                })
                .orElseThrow(() -> {
                    logger.error("Product with ID {} not found for update", productId);
                    return new ProductNotFoundException("Product with ID " + productId + " not found");
                });
    }

    // Search for a product by ID
    public Product searchProduct(Integer productId) {
        logger.info("Searching for product with ID: {}", productId);
        return productRepository.findById(productId)
                .orElseThrow(() -> {
                    logger.error("Product with ID {} not found", productId);
                    return new ProductNotFoundException("Product with ID " + productId + " not found");
                });
    }

    // Get all products
    public List<Product> getAllProducts() {
        logger.info("Fetching all products");
        return productRepository.findAll();
    }
    
 // Patch update of product details
    public Product patchProduct(Integer productId, Map<String, Object> updates) {
        logger.info("Attempting to patch update to product with ID: {} with details: {}", productId, updates);
        return productRepository.findById(productId)
                .map(product -> {
                    if (updates.containsKey("productName")) {
                        product.setProductName((String) updates.get("productName"));
                    }
                    if (updates.containsKey("productDescription")) {
                        product.setProductDescription((String) updates.get("productDescription"));
                    }
                    if (updates.containsKey("productPrice")) {
                        product.setProductPrice((Double) updates.get("productPrice"));
                    }
                    Product updatedProduct = productRepository.save(product);
                    logger.info("Product with ID {} patch updated successfully", productId);
                    return updatedProduct;
                })
                .orElseThrow(() -> {
                    logger.error("Product with ID {} not found for patch update", productId);
                    return new ProductNotFoundException("Product with ID " + productId + " not found");
                });
    }
}

