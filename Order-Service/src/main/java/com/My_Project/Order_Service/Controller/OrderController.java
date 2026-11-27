package com.My_Project.Order_Service.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.My_Project.Order_Service.Dto.OrderResponseDTO;
import com.My_Project.Order_Service.Dto.ProductDTO;
import com.My_Project.Order_Service.Entity.Order;
import com.My_Project.Order_Service.Repository.OrderRepository;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	@Autowired
	private OrderRepository orderrepository ;
	
	@Autowired
	private WebClient.Builder  webClientBuilder ;
	
	// Create a Method to place method
	
	@PostMapping("/placeOrder")
	public Mono<ResponseEntity<OrderResponseDTO>> placeOrder(@RequestBody Order order)
	{
		  return webClientBuilder.build()
	                .get()
	                .uri("http://localhost:8081/products/" + order.getProductid())
	                .retrieve()
	                .bodyToMono(ProductDTO.class)
	                .map(productDto -> {

	                    OrderResponseDTO responseDTO = new OrderResponseDTO();

	                  
	                    responseDTO.setProductid(order.getProductid());
	                    responseDTO.setQuantity(order.getQuantity());

	                    responseDTO.setProductname(productDto.getName());
	                    responseDTO.setProductprice(productDto.getPrice());

	                    responseDTO.setTotalprice(
	                            order.getQuantity() * productDto.getPrice());

	                  
	                    orderrepository.save(order);
	                    responseDTO.setOrderid(order.getId());
	                    return ResponseEntity.ok(responseDTO);
	                    
	                });
			}
	
	// Get all Orders
	@GetMapping
	public List<Order> getAllOrder()
	{
		return orderrepository.findAll();
	}
	
	
	
	
	
	
}
