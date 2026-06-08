package com.sharmahsivansh2907.ProductJPA.repo;

import com.sharmahsivansh2907.ProductJPA.entitiy.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    List<Product> findByTitle(String title);
    List<Product> findByCreatedAtAfter(LocalDateTime after);
    List<Product> findByQuantityAndPrice(int quantity, BigDecimal price);
    List<Product> findByTitleLike(String string);
    List<Product> findByTitleContaining(String string);
    List<Product> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    List<Product> findByTitleOrderByPrice(String title);
    List<Product> findByOrderByPriceDesc();
    List<Product> findBy(Sort sort);
}
