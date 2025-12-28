package com.demo_entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String p_name;
	private String details;
	private String img;
	private String price;
	
	public product(int id, String p_name, String details, String img, String price) {
		super();
		this.id = id;
		this.p_name = p_name;
		this.details = details;
		this.img = img;
		this.price = price;
	}
	public product() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public String getP_name() {
		return p_name;
	}
	public void setP_name(String p_name) {
		this.p_name = p_name;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
	}
	public String getImg() {
		return img;
	}
	public void setImg(String img) {
		this.img = img;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "product [id=" + id + ", p_name=" + p_name + ", details=" + details + ", img=" + img + ", price=" + price
				+ "]";
	}
	
	
	
	
	
	
}
