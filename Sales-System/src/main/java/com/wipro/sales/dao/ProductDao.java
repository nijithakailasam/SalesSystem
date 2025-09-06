package com.wipro.sales.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import com.wipro.sales.bean.Product;

@Repository
public class ProductDao {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	public int insertProduct(Product product) {
	    String sql = "INSERT INTO products (product_id, product_name, quantity_on_hand, product_unit_price, reorder_level) VALUES (?, ?, ?, ?, ?)";
	    return jdbcTemplate.update(sql,
	            product.getProductId(),
	            product.getProductName(),
	            product.getQuantityOnHand(),
	            product.getProductUnitPrice(),
	            product.getReorderLevel());
	}

	public Product getProductById(String productId) {
	    String sql = "SELECT * FROM products WHERE product_id = ?";
	    return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Product.class), productId);
	}
	public List<Product> getAllProducts() {
	    String sql = "SELECT * FROM products";
	    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Product.class));
	}

	// 4. Update product
	public int updateProduct(Product product) {
	    String sql = "UPDATE products SET product_name = ?, quantity_on_hand = ?, product_unit_price = ?, reorder_level = ? " +
	                 "WHERE product_id = ?";
	    return jdbcTemplate.update(sql,
	            product.getProductName(),
	            product.getQuantityOnHand(),
	            product.getProductUnitPrice(),
	            product.getReorderLevel(),
	            product.getProductId());
	}

	// 5. Delete product by ID
	public int deleteProduct(String productId) {
	    String sql = "DELETE FROM products WHERE product_id = ?";
	    return jdbcTemplate.update(sql, productId);
	}

}
