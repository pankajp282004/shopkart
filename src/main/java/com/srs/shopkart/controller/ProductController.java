package com.srs.shopkart.controller;


import com.srs.shopkart.model.Category;
import com.srs.shopkart.model.Product;
import com.srs.shopkart.service.ProductService;
import org.apache.catalina.LifecycleState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("product")
public class ProductController {

    @Autowired
    private ProductService productService;


    @GetMapping("/getbycategoryid/{id}")
    public List<Product> getByCategoryId(@PathVariable Long id){
        return productService.getByCategoryId(id);

    }

    @GetMapping("/getall")
    public List<Product> getAllProduct(){
        return productService.getAllProduct();
    }

    @PostMapping("/addproduct/{id}")
    public Product addproduct(@PathVariable Long id, @RequestBody Product product){
        return productService.addProduct(id,product);
    }

    @PutMapping("/update/{id}")
    public Product update(@PathVariable Long id,@RequestBody Product newData){
        return productService.update(id,newData);
    }

    @DeleteMapping("/deleteproduct/{id}")
    public String deleteProduct(@PathVariable Long id){
        productService.delete(id);
        return "Deleted ";
    }


}


