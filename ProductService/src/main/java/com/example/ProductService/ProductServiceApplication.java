package com.example.ProductService;

import com.example.ProductService.models.Product;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ProductServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(ProductServiceApplication.class, args);

//		Product product = new Product();
//		product.setTitle("iPhone 15 pro");
	}

	}

