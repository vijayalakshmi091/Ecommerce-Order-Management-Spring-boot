package com.example.demo.entity;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Orderentity {
	
	@Id
	private int Customer_id;
	private String customer_name;
	private String product_name;
	private double price;
	private int Quantity;
	private Date Order_date;
	private String Delivered_status;
	private String Address;
	public int getCustomer_id() {
		return Customer_id;
	}
	public void setCustomer_id(int customer_id) {
		Customer_id = customer_id;
	}
	public String getCustomer_name() {
		return customer_name;
	}
	public void setCustomer_name(String customer_name) {
		this.customer_name = customer_name;
	}
	public String getProduct_name() {
		return product_name;
	}
	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuantity() {
		return Quantity;
	}
	public void setQuantity(int quantity) {
		Quantity = quantity;
	}
	public Date getOrder_date() {
		return Order_date;
	}
	public void setOrder_date(Date order_date) {
		Order_date = order_date;
	}
	public String getDelivered_status() {
		return Delivered_status;
	}
	public void setDelivered_status(String delivered_status) {
		Delivered_status = delivered_status;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public Orderentity(int customer_id, String customer_name, String product_name, double price, int quantity,
			Date order_date, String delivered_status, String address) {
		super();
		Customer_id = customer_id;
		this.customer_name = customer_name;
		this.product_name = product_name;
		this.price = price;
		Quantity = quantity;
		Order_date = order_date;
		Delivered_status = delivered_status;
		Address = address;
	}
	public Orderentity() {
		super();
		// TODO Auto-generated constructor stub
	}

	
}