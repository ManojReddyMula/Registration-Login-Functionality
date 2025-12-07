package com.sample.productcatalog.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

@Entity
@Table(name="user")
 public class User {
	

	@jakarta.persistence.Id
	@GeneratedValue (strategy =GenerationType.AUTO)
	
	private Long Id;
	
	@Column(unique = true, nullable = false)
	
	private String username;
	
	@Column(unique = true, nullable = false)
	
	private String password;

	public User(Long id, String username, String password) {
		super();
		Id = id;
		this.username = username;
		this.password = password;
	}

	public User() {
		super();
	}

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
	

	
	
	
	
}
