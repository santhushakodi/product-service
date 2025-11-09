package com.santhusha.microservices.product.repository;

import com.santhusha.microservices.product.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface ProductRepository extends MongoRepository<Product, String> {

}
