package com.sharmahsivansh2907.ProductJPA;

import com.sharmahsivansh2907.ProductJPA.entitiy.Product;
import com.sharmahsivansh2907.ProductJPA.repo.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
class ProductJpaApplicationTests {

	@Autowired
	private ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testRepository(){
		Product productEntity = Product.builder()
				.sku("nestle234")
				.price(BigDecimal.valueOf(123.45))
				.title("Nestle Chocolate")
				.quantity(12)
				.build();
	 	Product saveProductEntity =  productRepository.save(productEntity);
		System.out.println(saveProductEntity);
	}

	@Test
	void getRepository(){
		List<Product> entities = productRepository.findAll();
		System.out.println(entities);
	}

	@Test
	void getRepositoryByTitles(){
		List<Product> entities = productRepository.findByTitle("Parley Biscuits");
		System.out.println(entities);
	}

	@Test
	void getRepositoryByCreatedAtAfter(){
		List<Product> entities = productRepository.findByCreatedAtAfter(LocalDateTime.of(2024, 1, 1,0,0,0));
		System.out.println(entities);
	}

	@Test
	void getRepositoryByQuantitiesAndPrice(){
		List<Product> entities = productRepository.findByQuantityAndPrice(100,BigDecimal.valueOf(20.4));
		System.out.println(entities);
	}

	@Test
	void getRepositoryByTitleLike(){
		List<Product> entities = productRepository.findByTitleLike("%Biscuits%");
		System.out.println(entities);
	}

	@Test
	void getRepositoryByTitleContaining(){
		List<Product> entities = productRepository.findByTitleContaining("Biscuits");
		System.out.println(entities);
	}

	@Test
	void getRepositoryByTitleContainingIgnoreCase(){
		List<Product> entities = productRepository.findByTitleContainingIgnoreCase("Biscuits",null);
		System.out.println(entities);
	}

	@Test
	void getRepositoryByTitleOrderByPrice(){
		List<Product> entities = productRepository.findByTitleOrderByPrice("Parley Biscuits");
		System.out.println(entities);
	}

}
