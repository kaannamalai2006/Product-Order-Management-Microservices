package com.My_Project.Product_Service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.My_Project.Product_Service.entity.Product;
import com.My_Project.Product_Service.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	ProductRepository  productrepo ;
	
			// Create a Product
	@PostMapping
	public Product addProduct(@RequestBody Product product)
	{
		Product saveddata =  productrepo .save(product);
		
		return saveddata ;
	}
	
			//Get all Product
	@GetMapping
	public List<Product> getAllProduct()
	{
		return productrepo.findAll();
	}
	
			// Get by Id
	@GetMapping("/{productId}")
	public 	ResponseEntity<Product>	 getById(@PathVariable Long productId)
	{
		
		Product product = productrepo.findById(productId)
				.orElseThrow(()-> new RuntimeException("Product not found with id:"+ productId));
		
		return ResponseEntity.ok(product);
		
	}
	
			// Update by ID
	@PutMapping("/{productid}")
	public ResponseEntity<Product> updateData(@PathVariable Long productid , @RequestBody Product updateProduct )
	{
		Product p = productrepo.findById(productid).orElseThrow(()-> new RuntimeException("Product not found with "+ productid));
		
		p.setName(updateProduct.getName());
		p.setPrice(updateProduct.getPrice());
		
//		Product savedProduct = productrepo.save(p);
		
		return ResponseEntity.ok(productrepo.save( p ) ); 
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
