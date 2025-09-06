package com.wipro.sales.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.sales.bean.Product;
import com.wipro.sales.dao.ProductDao;

@Service
public class Administrator {
	@Autowired
	private ProductDao productDao;

	public String insertProduct(Product p) {
	    try {
	        productDao.insertProduct(p);
	        return "Product inserted successfully";
	    } catch (Exception e) {
	        return "Error: " + e.getMessage();
	    }
	}
	public Product getProductById(String id) {
	    return productDao.getProductById(id);
	}

	// 3. Get all products
	public List<Product> getAllProducts() {
	    return productDao.getAllProducts();
	}

	// 4. Update a product
	public String updateProduct(Product p) {
	    try {
	        int result = productDao.updateProduct(p);
	        return result > 0 ? "Product updated successfully" : "Product not found";
	    } catch (Exception e) {
	        return "Error updating product: " + e.getMessage();
	    }
	}

	// 5. Delete a product
	public String deleteProduct(String id) {
	    int result = productDao.deleteProduct(id);
	    return result > 0 ? "Product deleted successfully" : "Product not found";
	}
}
