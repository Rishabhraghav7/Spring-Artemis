package com.example.evaluation.services;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.evaluation.Model.OrdersDTO;
import com.example.evaluation.Model.ProductsDTO;
import com.example.evaluation.Producer.Producer;
import com.example.evaluation.repository.HomeRepo;



@Service
public class HomeService {
	
	private static final Logger logger = LoggerFactory.getLogger(HomeService.class);
	private HomeRepo repo;
	private Producer producer;
	public HomeService(HomeRepo repo,Producer producer) {
		this.repo = repo;
		this.producer = producer;
	}
	public String processOrder(List<OrdersDTO> orders) {
//		logger.atError();	evaluation ,waste 	
		 OrdersDTO response = new OrdersDTO();//after eval 
		try {
			for(OrdersDTO o : orders) {
				//check for product availability
				//empty also gets validated
				logger.info(o.getProductName());
				logger.info("printmm");// eval not needed 
				List<ProductsDTO> products = repo.getProductsByName(o.getProductName());
				if(products.isEmpty()) {
					logger.info("No products found");
					
					return "No profucts found as "+o.getProductName();
//					keep like this + change return type to OrdersDTO in home controller
//					if needed message also add a String message in OrdersDTO to display 
//					response.setStatus(OrdersDTO.Status.FAILED);
//	                return response;
				}
				//price validation
				if(o.getPrice()<1) {
					return "Products price is less than 1 must be greater than zero";
				}if(o.getQuantity().equals(0)) {
					return "Quantity must be greater than zero";
				}
				//check quantity with db
//				ProductsDTO product = (ProductsDTO) products; Evaluation 
				ProductsDTO product = products.get(0);// correction
				if(product.getStock()<o.getQuantity()) {
					o.setStatus(OrdersDTO.Status.REJECTED);//after eval orders table
					repo.saveOrder(o);//after eval orders table
					logger.info("insufficient quantity");
					return "insufficient quantity available";
				}
				//after eval
				else {
					o.setStatus(OrdersDTO.Status.ACCEPTED);
					repo.saveOrder(o);
					logger.info("order accepted for{}",o.getProductName());
				}
				//during eval 
//				else {
//					repo.
//				}
			}
			//after all validation the order is sent to producer 
			for(OrdersDTO o :orders) {
				producer.send(o);
			}
		} catch (Exception e) {
//			logger.info("order failed to place",e.getMessage());eval
			logger.error("order failed to place: {}", e.getMessage()); //ai 
		}
		return "order placed sucessfully";
	}
	
	public List<ProductsDTO> getSelectedProducts(){
		
		List<ProductsDTO> sProducts = repo.getSelectedProducts();
		for(ProductsDTO p : sProducts) {
			Double tempPrice = p.getPrice() - (p.getPrice()* (p.getDiscount()/100));
			p.setPrice(tempPrice);
		}
		return sProducts;
	}
	public List<ProductsDTO> getAll(){
		return repo.getAllProducts();
	}
}

//

// ai code 
//public String processOrder(List<OrdersDTO> orders) {
//    try {
//        // Loop 1 — validate all
//        for (OrdersDTO o : orders) {
//            logger.info("Validating order for: {}", o.getProductName());
//
//            List<ProductsDTO> products = repo.getProductsByName(o.getProductName());
//
//            if (products.isEmpty()) {
//                return "No products found: " + o.getProductName();
//            }
//
//            if (o.getPrice() < 1) {
//                return "Price must be greater than zero";
//            }
//
//            if (o.getQuantity().equals(0)) {
//                return "Quantity must be greater than zero";
//            }
//
//            ProductsDTO product = products.get(0);  // ✅ fixed cast
//
//            if (product.getStock() < o.getQuantity()) {
//                logger.info("Insufficient stock for: {}", o.getProductName());
//                return "Insufficient stock for: " + o.getProductName();
//            }
//        }
//
//        // Loop 2 — all valid, send to queue
//        for (OrdersDTO o : orders) {
//            producer.send(o);
//        }
//
//    } catch (Exception e) {
//        logger.error("Order failed to place: {}", e.getMessage());  // ✅ fixed
//    }
//
//    return "Order placed successfully";
//}
