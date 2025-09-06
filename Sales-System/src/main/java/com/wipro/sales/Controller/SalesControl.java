package com.wipro.sales.Controller;
import com.wipro.sales.bean.sales;
import com.wipro.sales.service.Administrator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/api/sales")
public class SalesControl {
	@Autowired
	private Administrator administrator;

	@PostMapping
	public String addSale(@RequestBody sales sale) {
	    return administrator.addSale(sale);
	}

	@GetMapping
	public List<sales> getAllSales() {
	    return administrator.getAllSales();
	}

	@GetMapping("/{id}")
	public Optional<sales> getSaleById(@PathVariable String id) {
	    return administrator.getSaleById(id);
	}

	@DeleteMapping("/{id}")
	public String deleteSale(@PathVariable String id) {
	    return administrator.deleteSale(id);
	}

	@PutMapping
	public String updateSale(@RequestBody sales sale) {
	    return administrator.updateSale(sale);
	}

}
