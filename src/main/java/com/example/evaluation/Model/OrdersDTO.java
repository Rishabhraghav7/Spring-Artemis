package com.example.evaluation.Model;

import java.io.Serializable;

import org.springframework.stereotype.Component;

@Component
public class OrdersDTO implements Serializable{
private static final long serialVersionUID = 1L;

	
	// added after evaluation 
    public enum Status {
        ACCEPTED,
        REJECTED,
        FAILED
    }//
    
    private Integer orderNumber;
	private String productName;
	private Integer quantity;
	private Double price;
	private Status status;//after eval
	
	public OrdersDTO() {
		
	}
	
	public OrdersDTO(Integer orderNumber, String productName, Integer quantity, Double price) {
		
		this.orderNumber = orderNumber;
		this.productName = productName;
		this.quantity = quantity;
		this.price = price;
	}
	public Integer getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(Integer orderNumber) {
		this.orderNumber = orderNumber;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	
	//added after evaluation 
    // getter and setter
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }
	
	
}
