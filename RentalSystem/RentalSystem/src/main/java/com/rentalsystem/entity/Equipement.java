package com.rentalsystem.entity;

import jakarta.persistence.*;
@Entity
public class Equipement {
	@Id
	@GeneratedValue
private Long id;
private String name;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public Double getPriceperDay() {
	return priceperDay;
}
public void setPriceperDay(Double priceperDay) {
	this.priceperDay = priceperDay;
}
public int getAvailableQuantity() {
	return availableQuantity;
}
public void setAvailableQuantity(int availableQuantity) {
	this.availableQuantity = availableQuantity;
}
private String category;
private Double priceperDay;
private int availableQuantity;

}
