package com.example.ProductService.services;

import com.example.ProductService.Repository.CategoryRepository;
import com.example.ProductService.Repository.ProductRepository;
import com.example.ProductService.exceptions.ProductNotFoundException;
import com.example.ProductService.models.Category;
import com.example.ProductService.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.client.RestTemplate;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static org.antlr.v4.runtime.tree.xpath.XPath.findAll;

//------------------------------------------------

//@Service("selfProductService")
//public class SelfProductService implements ProductService{
//
//    private ProductRepository productRepository ;
//    private CategoryRepository categoryRepository ;
//
//    public SelfProductService(ProductRepository productRepository,
//                              CategoryRepository categoryRepository) {
//        this.productRepository = productRepository;
//        this.categoryRepository = categoryRepository;
//    }
//
//    @Override
//    public Product getSingleProduct(Long productId) throws ProductNotFoundException {
//
//        // Make a call to DB to fetch a product with given id.
//        Optional<Product> productOptional = productRepository.findById(productId);
//
//        if (productOptional.isEmpty()) {
//            throw new ProductNotFoundException("Product with id: " + productId + " doesn't exist");
//        }
//
//        return productOptional.get();
//    }
//------------------------------------------------------

@Service("selfProductService")
public class SelfProductService implements ProductService{

    private ProductRepository productRepository ;
    private CategoryRepository categoryRepository ;
    private RedisTemplate<String ,  Object > redisTemplate ;

    public SelfProductService(ProductRepository productRepository,
                              CategoryRepository categoryRepository,
                              RedisTemplate<String ,  Object > redisTemplate) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.redisTemplate = redisTemplate ;
    }

    @Override
    public Product getSingleProduct(Long productId) throws ProductNotFoundException {

        // try to get the redis
        Product product = (Product) redisTemplate.opsForHash().get("PRODUCTS" , "PRODUCT_" + productId) ;

        if(product != null){
            return product ; //  cache hit
        }

        // Make a call to DB to fetch a product with given id.
        //  Fallback to DB
        Optional<Product> productOptional = productRepository.findById(productId);

        if (productOptional.isEmpty()) {
            throw new ProductNotFoundException("Product with id: " + productId + " doesn't exist");
        }

        product = productOptional.get() ;

        redisTemplate.opsForHash().put("PRODUCTS" , "PRODUCTS_" + productId , product) ;

        return product;
    }


    @Override
    public Page<Product> getAllProducts(int pageNumber , int pageSize) {

//        Sort sort = Sort.by("price").ascending().and(Sort.by("title").descending()) ;

        return  productRepository.findAll(PageRequest.of(pageNumber,pageSize , Sort.by("price").ascending().and(Sort.by("title").descending())) );



    }

//  patch
    @Override
    public Product updateProduct(Long id, Product product) throws ProductNotFoundException  {

        Optional<Product> optionalProduct = productRepository.findById(id);

        if (optionalProduct.isEmpty()) {
            throw new ProductNotFoundException("Product with id : " + id + " doesn't exist");
        }

        Product productInDB = optionalProduct.get();

        if (product.getTitle() != null) {
            productInDB.setTitle(product.getTitle());
        }

        if (product.getPrice() != null) {
            productInDB.setPrice(product.getPrice());
        }
        return productRepository.save(productInDB);
    }

    @Override
    public Product replaceProduct(Long id, Product product) {
        return null;
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public Product addNewProduct(Product product) {
        Category category = product.getCategory();
        return productRepository.save(product);
    }
}
