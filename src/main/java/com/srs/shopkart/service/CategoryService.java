package com.srs.shopkart.service;

import com.srs.shopkart.exception.ResourceNotFound;
import com.srs.shopkart.model.Category;
import com.srs.shopkart.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private  CategoryRepository categoryRepository;

    public List<Category> getAll(){
        return categoryRepository.findAll();
    }

    public Category save(Category category){
        return categoryRepository.save(category);
    }

    public Category getById(Long id){
        return categoryRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFound("Not Found "+id));
    }

    public void delete(Long id){
        Category category=getById(id);
        categoryRepository.delete(category);

    }

    public Category update(Long id,Category newData){
        Category category=getById(id);
        category.setName(newData.getName());
        return categoryRepository.save(newData);

    }


}
