package com.example.product_description.repository;

import com.example.product_description.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepo extends JpaRepository<Products, Integer>{


}
