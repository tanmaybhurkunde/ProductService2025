package com.example.ProductService.controllers;

import com.example.ProductService.commons.AuthUtil;
import com.example.ProductService.exceptions.ProductNotFoundException;
import com.example.ProductService.models.Product;
import com.example.ProductService.services.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Qualifier;

import java.util.List;

// defining the file is controller
@RestController
// defining or narrowing the link
@RequestMapping("/products")
public class ProductController {
    private ProductService productService;
    private AuthUtil authUtil;

    public ProductController(@Qualifier("selfProductService")
                             ProductService productService,
                             AuthUtil authUtil) {
        this.productService = productService;
        this.authUtil = authUtil;
    }
    // http://localhost:8080/products/10
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") Long id) throws ProductNotFoundException {
        System.out.println("Got the request in ProductService!!");

        ResponseEntity<Product> response = new ResponseEntity<>(
                productService.getSingleProduct(id),
                HttpStatus.OK
        );
        return response;
    }

@GetMapping()
public Page<Product> getAllProducts(@RequestParam("pageNumber") int pageNumber , @RequestParam("pageSize") int pageSize ){
        return productService.getAllProducts(pageNumber,pageSize) ;
}

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable("id") Long productId) {
        productService.deleteProduct(productId);
    }

    // PATCH -> http://localhost:8080/products/1
    @PatchMapping("/{id}")
    public Product updateProduct(@PathVariable("id") Long id, @RequestBody Product product) throws ProductNotFoundException {
        return productService.updateProduct(id, product);
    }

    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable("id") Long id, @RequestBody Product product) {
        return null;
    }

//    @ExceptionHandler(ArithmeticException.class)
//    public ResponseEntity<String> handleArithmeticException() {
//        ResponseEntity<String> response = new ResponseEntity<>(
//                "ArrayIndexOutOfBoundsException has happened, Inside the controller",
//                HttpStatus.BAD_REQUEST
//        );
//
//        return response;
//    }

    @PostMapping
    public Product addNewProduct(@RequestBody Product product) {

        return productService.addNewProduct(product);
    }

}