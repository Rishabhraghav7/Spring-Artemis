package com.example.evaluation.repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.evaluation.Model.OrdersDTO;
import com.example.evaluation.Model.ProductsDTO;


import java.util.List;

@Repository

public class HomeRepo {
	private static final Logger logger = LoggerFactory.getLogger(HomeRepo.class);
	
	private NamedParameterJdbcTemplate jdbc;
	private Rowmapper rowmapper;
	public HomeRepo(NamedParameterJdbcTemplate jdbc,Rowmapper rowmapper) {
		this.jdbc = jdbc;
		this.rowmapper = rowmapper;
	}
	String sqString="Select * from products";
	
	
	//get detalis of all products
	public List<ProductsDTO> getAllProducts() {
		MapSqlParameterSource parameterSource = new MapSqlParameterSource();
		return jdbc.query(sqString, parameterSource,rowmapper);
	}
	
	
	//get by name 
	String getByName = "Select * from products where name =:productName";
	public List<ProductsDTO> getProductsByName(String name){
		MapSqlParameterSource parameterSource = new MapSqlParameterSource();
		parameterSource.addValue("productName", name);
		return jdbc.query(getByName, parameterSource,rowmapper);
	}
	
	//only selected parameters 
	String selectedProduct ="Select * from products where status = 'ACTIVE' and stock>0";
	public List<ProductsDTO> getSelectedProducts(){
		MapSqlParameterSource parameterSource = new MapSqlParameterSource();
//		parameterSource.addValue("id", parameterSource);eval
//		parameterSource.addValue("name", parameterSource);eval
//		parameterSource.addValue("price", parameterSource);eval
//		parameterSource.addValue("discount", parameterSource);eval
//		parameterSource.addValue("category", parameterSource);eval
//		parameterSource.addValue("Stock", parameterSource);eval
		// ❌ wrong — adding parameterSource into itself, makes no sense not needed
		// your SQL has no named params, so no need to add values 
		return jdbc.query(selectedProduct, rowmapper);
	}
	//in the above function mention selected fields to get the selected fileds for Q2
	
	//reduce quantity after order
	String update = "UPDATE products set stock = stock - :qty where name = :productName ";
	public void reduceQuantity(Integer stock , String productName ) {
		MapSqlParameterSource parameterSource = new MapSqlParameterSource();
		parameterSource.addValue("qty", stock);
		parameterSource.addValue("productName", productName);
		 jdbc.update(update, parameterSource);
	}
	
	
	//after evaluation
	String insertorder = "insert into orders (order_number , product_name , price ,quantity,status ) values (:ordernumber , :productName , :price , :quantity , :status)";
	public void saveOrder(OrdersDTO order) {
		MapSqlParameterSource parameterSource = new MapSqlParameterSource();
		parameterSource.addValue("ordernumber", order.getOrderNumber());
		parameterSource.addValue("productName", order.getProductName());
		parameterSource.addValue("price", order.getPrice());
		parameterSource.addValue("quantity", order.getQuantity());
		
		parameterSource.addValue("status", order.getStatus().name());
		jdbc.update(insertorder, parameterSource);
	}
}
