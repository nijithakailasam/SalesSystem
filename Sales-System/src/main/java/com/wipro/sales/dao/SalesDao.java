package com.wipro.sales.dao;

import com.wipro.sales.bean.sales;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SalesDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	// 1. Insert a new sale
	public int insertSale(sales sale) {
	    String sql = "INSERT INTO sales (sale_id, sale_date, product_id, quantity_sold, sales_price_per_unit) " +
	                 "VALUES (?, ?, ?, ?, ?)";
	    return jdbcTemplate.update(sql,
	            sale.getSaleId(),
	            sale.getSaleDate(),
	            sale.getProductId(),
	            sale.getQuantitySold(),
	            sale.getSalesPricePerUnit());
	}

	// 2. Get a sale by ID
	public Optional<sales> getSaleById(String saleId) {
	    String sql = "SELECT * FROM sales WHERE sale_id = ?";
	    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(sales.class), saleId)
	                       .stream().findFirst();
	}

	// 3. Get all sales
	public List<sales> getAllSales() {
	    String sql = "SELECT * FROM sales";
	    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(sales.class));
	}

	// 4. Delete a sale by ID
	public int deleteSale(String saleId) {
	    String sql = "DELETE FROM sales WHERE sale_id = ?";
	    return jdbcTemplate.update(sql, saleId);
	}

	// 5. Update a sale
	public int updateSale(sales sale) {
	    String sql = "UPDATE sales SET sale_date = ?, product_id = ?, quantity_sold = ?, sales_price_per_unit = ? " +
	                 "WHERE sale_id = ?";
	    return jdbcTemplate.update(sql,
	            sale.getSaleDate(),
	            sale.getProductId(),
	            sale.getQuantitySold(),
	            sale.getSalesPricePerUnit(),
	            sale.getSaleId());
	}

}