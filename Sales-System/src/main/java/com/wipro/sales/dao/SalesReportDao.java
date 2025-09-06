package com.wipro.sales.dao;

import org.springframework.beans.factory.annotation.Autowired;
import com.wipro.sales.bean.SalesReport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class SalesReportDao {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	public List<SalesReport> getAllSalesReport() {
	    String sql = "SELECT s.sale_id, s.sale_date, p.product_id, p.product_name, " +
	                 "s.quantity_sold, s.sales_price_per_unit, p.product_unit_price " +
	                 "FROM sales s " +
	                 "JOIN products p ON s.product_id = p.product_id " +
	                 "ORDER BY s.sale_date DESC";

	    return jdbcTemplate.query(sql, new SalesReportMapper());
	}

	private static class SalesReportMapper implements RowMapper<SalesReport> {
	    @Override
	    public SalesReport mapRow(ResultSet rs, int rowNum) throws SQLException {
	        SalesReport report = new SalesReport();
	        report.setSaleId(rs.getString("sale_id"));
	        report.setSaleDate(rs.getDate("sale_date"));
	        report.setProductId(rs.getString("product_id"));
	        report.setProductName(rs.getString("product_name"));
	        report.setQuantitySold(rs.getInt("quantity_sold"));
	        report.setSalesPricePerUnit(rs.getDouble("sales_price_per_unit"));
	        report.setProductUnitPrice(rs.getDouble("product_unit_price"));
	        return report;
	    }
	}

}
