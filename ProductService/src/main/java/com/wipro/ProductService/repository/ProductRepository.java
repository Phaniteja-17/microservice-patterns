package com.wipro.ProductService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.ProductService.model.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>{

}
