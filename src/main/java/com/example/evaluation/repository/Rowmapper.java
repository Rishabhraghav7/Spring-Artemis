package com.example.evaluation.repository;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.example.evaluation.Model.ProductsDTO;


@Component
public class Rowmapper implements RowMapper<ProductsDTO>{
	 @Override
	public ProductsDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
	     ProductsDTO p = new ProductsDTO();
	     p.setId(rs.getInt("id"));
	     p.setName(rs.getString("name"));
	     p.setDescription(rs.getString("description"));
	     p.setPrice(rs.getDouble("price"));
	     p.setDiscount(rs.getDouble("discount"));
	     p.setStock(rs.getInt("stock"));
//	     p.setStatus(rs.getString("status"));
	     p.setStatus(null);
	     
//	     p.setStatus( (String)rs.getObject("status"));
	     p.setWeight(rs.getDouble("weight"));
	     p.setStatus(ProductsDTO.Status.valueOf(rs.getString("status")));//ai 

	     return p;
}
}