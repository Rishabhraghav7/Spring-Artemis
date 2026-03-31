package com.example.evaluation.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.evaluation.Model.OrdersDTO;
import com.example.evaluation.Model.ProductsDTO;

import com.example.evaluation.services.HomeService;



@RestController
@RequestMapping("/api")
public class HomeController {
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	private HomeService service;

	public HomeController (HomeService service) {
		this.service = service;
		
	}
	
@PostMapping("/order")
	public String getOrders(@RequestBody List<OrdersDTO> orders) {
		return service.processOrder(orders);
	}
	
//@GetMapping("/selected")//eval

//after eval
@GetMapping("/products")
public List<ProductsDTO> selectedProducts(){
	
	return service.getSelectedProducts();
}
@GetMapping("/getall")
public List<ProductsDTO> getAll(){
	return service.getAll();
}


}

//❌  Save order to orders table with status = ACCEPTED / REJECTED

//
//❌  Validation returns { status: "FAILED" }
//→ your service returns plain String
//→ should return an object with status field
//
//❌  JUnit tests
//→ not written yet


//q2

//❌  category field
//→ not in ProductsDTO
//→ not in Rowmapper
//→ not in DB table
//
//❌  inStock field (true/false)
//→ not in ProductsDTO
//→ not calculated in service
//
//❌  finalPrice calculation
//→ getSelectedProducts() does calculate it ✅
//→ but sets it back to price field
//→ should be a separate finalPrice field
//
//❌  GET /api/products endpoint
//→ you have /api/selected ← wrong path
//→ should be /api/products

