package com.srs.shopkart.service;


import com.srs.shopkart.exception.ResourceNotFound;
import com.srs.shopkart.model.Category;
import com.srs.shopkart.model.Product;
import com.srs.shopkart.repository.CategoryRepository;
import com.srs.shopkart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;


    public Product addProduct(Long categoryId,Product product){
        Category category=categoryRepository.findById(categoryId)
                .orElseThrow(()->new ResourceNotFound("Category Not Found.. "+categoryId));
        product.setCategory(category);

        return productRepository.save(product);
    }

    public List<Product> getByCategoryId(Long categoryId){
        return productRepository.findByCategoryId(categoryId);
    }

    public List<Product> getAllProduct(){
        return productRepository.findAll();
    }

    public Product getById(Long id){
        return productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFound("Not Found "+id));

    }

    public void delete(Long id){
        Product product=getById(id);
        productRepository.delete(product);

    }

    public Product update(Long id,Product newData){
        Product product = getById(id);
        product.setName(newData.getName());
        product.setPrice(newData.getPrice());
        return product;
    }
}
