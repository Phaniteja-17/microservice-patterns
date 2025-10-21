package com.wipro.ProductService.controller;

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

import com.wipro.ProductService.model.Product;
import com.wipro.ProductService.service.ProductServiceClass;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    @Autowired
    private ProductServiceClass productService;

   // @PostMapping("/add")
   /* public ResponseEntity<Product> addProduct(@Valid @RequestBody Product product) {
        
       
    	 logger.info("Adding product: {}", product);
         Product createdProduct = productService.addProduct(product);
         logger.info("Product added successfully: {}", createdProduct);
         return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
   
    	}*/
    @PostMapping("/add")
	public ResponseEntity<Product> createProducts(@RequestBody Product product){
		return ResponseEntity.ok(productService.addProduct(product));
	}

    @DeleteMapping("/delete/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable @NotNull Integer productId) {
        logger.info("Attempting to delete product with ID: {}", productId);
        productService.deleteProduct(productId);
        logger.info("Product with ID {} deleted successfully", productId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/update/{productId}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable @NotNull Integer productId, @Valid @RequestBody Product newProductDetails) {
//        if (result.hasErrors()) {
//            logger.error("Validation failed for product update: {}", newProductDetails);
//            // Validation errors will be handled globally
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
        logger.info("Updating product with ID: {} with details: {}", productId, newProductDetails);
        Product updatedProduct = productService.updateProduct(productId, newProductDetails);
        logger.info("Product with ID {} updated successfully", productId);
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> searchProduct(@PathVariable @NotNull Integer productId) {
        logger.info("Searching for product with ID: {}", productId);
        Product product = productService.searchProduct(productId);
        logger.info("Product with ID {} found: {}", productId, product);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        logger.info("Fetching all products");
        List<Product> products = productService.getAllProducts();
        logger.info("Found {} products", products.size());
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
    
    @PatchMapping("/patchupdate/{productId}")
    public ResponseEntity<Product> patchProduct(
            @PathVariable @NotNull Integer productId, @RequestBody Map<String, Object> updates) {
        logger.info("Attempting to patch update to product with ID: {} with details: {}", productId, updates);
        Product updatedProduct = productService.patchProduct(productId, updates);
        logger.info("Product with ID {} patch updated successfully", productId);
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }
}

