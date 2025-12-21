package com.manojdev.address.address.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Address {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name="house_no",nullable = false)
	private String houseno;
	@Column(name="street",nullable = false)
	private String street;
	@Column(name="city",nullable = false)
	private String city;
	@Column(name="pincode",nullable = false)
	private String pincode;
	@Column(name="country",nullable = false)
	private String country;
	

	
	

}
