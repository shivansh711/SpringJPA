package com.sharmahsivansh2907.ProductJPA.controller;

import com.sharmahsivansh2907.ProductJPA.entitiy.Product;
import com.sharmahsivansh2907.ProductJPA.repo.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<Product> getAllProduct(){
        return productRepository.findByOrderByPriceDesc();
    }

    @GetMapping(path = "/getAllProducts")
    public List<Product> getAllProductSortBy(@RequestParam(defaultValue = "ID") String sortBy){
//        return productRepository.findBy(Sort.by(Sort.Direction.DESC ,sortBy, "price"));
        return productRepository.findBy(Sort.by(
                Sort.Order.desc(sortBy),
                Sort.Order.asc("price")
        ));
    }

}
