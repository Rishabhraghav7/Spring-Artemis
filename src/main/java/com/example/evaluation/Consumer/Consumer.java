package com.example.evaluation.Consumer;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import com.example.evaluation.Model.OrdersDTO;
import com.example.evaluation.repository.HomeRepo;

@Component//missed in eval 
public class Consumer {
	private static final Logger logger = LoggerFactory.getLogger(Consumer.class);
	private HomeRepo repo;
	public Consumer(HomeRepo repo) {
		this.repo = repo;
	}
	
@JmsListener(destination = "${queue.name}")
public void recive(List<OrdersDTO> orders) {
	// ✅ correct — receive single object
//	public void receive(OrdersDTO order)
		//orders printed in console
	// reduce function called to reduce quantity in DB
		for(OrdersDTO order: orders) {
			repo.reduceQuantity(order.getQuantity(), order.getProductName());
			logger.info("Order number",order.getOrderNumber(),"productName",order.getProductName(),"order quantity",order.getQuantity(),"order price",order.getPrice());
		}
	}
}


//
//logger.info("Order number: {} | productName: {} | quantity: {} | price: {}",
// order.getOrderNumber(),
// order.getProductName(),
// order.getQuantity(),
// order.getPrice()
//);