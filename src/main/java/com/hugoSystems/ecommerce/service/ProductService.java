package com.hugoSystems.ecommerce.service;

import com.hugoSystems.ecommerce.entity.Product;
import com.hugoSystems.ecommerce.repository.ProductRepo;
import com.hugoSystems.ecommerce.controller.ProductController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public Product save(Product product){

        return productRepo.save(product);
    }
}
