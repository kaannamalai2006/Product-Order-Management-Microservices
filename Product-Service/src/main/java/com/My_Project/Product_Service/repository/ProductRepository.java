package com.My_Project.Product_Service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.My_Project.Product_Service.entity.Product;


@Repository
public interface ProductRepository extends JpaRepository<Product , Long> {
	
}
