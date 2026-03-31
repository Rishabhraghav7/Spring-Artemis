package com.example.evaluation.Model;

import java.io.Serializable;

import org.springframework.stereotype.Component;


@Component
public class ProductsDTO implements Serializable{

	private static final long serialVersionUID = 1L;
	public enum Status{
		ACTIVE ,
		NOTACTIVE
	}
private Integer id;
private String name;
private String description;
private Double price;
private Double discount;
private Integer stock;
private Status status;
private Double weight;
public ProductsDTO() {
	
}
public ProductsDTO(Integer id, String name, String description, Double price, Double discount, Integer stock,
		Status status, Double weight) {
	this.id = id;
	this.name = name;
	this.description = description;
	this.price = price;
	this.discount = discount;
	this.stock = stock;
	this.status = status;
	this.weight = weight;
}
public Integer getId() {
	return id;
}
public void setId(Integer id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public Double getPrice() {
	return price;
}
public void setPrice(Double price) {
	this.price = price;
}
public Double getDiscount() {
	return discount;
}
public void setDiscount(Double discount) {
	this.discount = discount;
}
public Integer getStock() {
	return stock;
}
public void setStock(Integer stock) {
	this.stock = stock;
}
public Status getStatus() {
	return status;
}
public void setStatus(Status status) {
	this.status = status;
}
public Double getWeight() {
	return weight;
}
public void setWeight(Double weight) {
	this.weight = weight;
}


}
