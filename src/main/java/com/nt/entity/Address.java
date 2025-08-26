package com.nt.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "address")
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int adr_id;
	
	private String city;
	private String state;
	
	
	
	public Address() {
		super();
	}
	public Address(int adr_id, String city, String state) {
		super();
		this.adr_id = adr_id;
		this.city = city;
		this.state = state;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public int getAdr_id() {
		return adr_id;
	}
	public void setAdr_id(int adr_id) {
		this.adr_id = adr_id;
	}
	
}
