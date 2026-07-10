package com.supermarket.management_systemdemo.repository;

import com.supermarket.management_systemdemo.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ProductRepository extends MongoRepository<Product, String> {
    List<Product> findAllByOrderByNameAsc();
    List<Product> findByStockLessThan(int stockLimit);
    Product findByName(String name);
}