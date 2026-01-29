package com.mangodbproject.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.mangodbproject.model.Product;

public interface ProductRepository extends MongoRepository < Product, Long > {

}
