package com.example.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "patient_table")
public class Patient {

	@Id()
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	
	private String email;
	
	private String p_no;
	
	private String gender;

	public Patient(Long id, String name, String email, String p_no, String gender) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.p_no = p_no;
		this.gender = gender;
	}

	public long getId() {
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getpNo() {
		return p_no;
	}

	public void setpNo(String p_no) {
		this.p_no = p_no;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
}
