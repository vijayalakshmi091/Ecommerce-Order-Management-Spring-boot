package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Orderentity;
import com.example.demo.repository.Orderrepo;
import java.util.List;

@RestController

public class Ordercontroller {
	@Autowired
	public Orderrepo repo;
	
	@PostMapping("/add")
	public String addOrder(@RequestBody Orderentity ord) {
		try {
			repo.save(ord);
			return "order created";
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
		
	}
	
	@PutMapping("/update")
	public String updateOrder(@RequestBody Orderentity ord) {
		try {
			repo.save(ord);
			return "order updated";
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
		
	}
	
	@GetMapping("/get")
	public List<Orderentity>getorder() {
		try {
			return repo.findAll();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
		
	}
		
	@DeleteMapping("/delete/{Id}")
	public String delorder(@PathVariable int Id) {
		try {
			Orderentity ord=repo.getOne(Id);
			return "Order deleted";
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
		
	}
	
	@GetMapping("/get/{id}")
	public Orderentity getbyid(@PathVariable int id) {
		try {
			return repo.findById(id).orElse(null);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
		
	}
		
	

}
