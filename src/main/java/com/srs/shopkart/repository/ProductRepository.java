package com.srs.shopkart.repository;

import com.srs.shopkart.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.codec.json.KotlinSerializationJsonDecoder;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

//    List<Product> getAllProduct();

    List<Product> findByCategoryId(Long categoryId);
}
