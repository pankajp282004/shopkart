package com.srs.shopkart.controller;


import com.srs.shopkart.model.Category;
import com.srs.shopkart.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/getall")
    public List<Category> getAll(){
        return categoryService.getAll();
    }

    @PostMapping("/addcategory")
    public Category save(@RequestBody Category category){
        return categoryService.save(category);
    }

    @PutMapping("/update/{id}")
    public Category update(@PathVariable Long id,@RequestBody Category newData){
        return categoryService.update(id,newData);
    }

    @DeleteMapping("/delete/{id)")
    public String delete(Long id) {
        categoryService.delete(id);
        return "Deleted ";

    }
}
