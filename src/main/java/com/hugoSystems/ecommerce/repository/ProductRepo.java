package com.hugoSystems.ecommerce.repository;

import com.hugoSystems.ecommerce.entity.Product;
import com.hugoSystems.ecommerce.controller.ProductController;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, Long>{

}
