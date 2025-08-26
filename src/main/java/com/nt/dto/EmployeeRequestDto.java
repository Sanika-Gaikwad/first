package com.nt.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.PositiveOrZero;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

public class EmployeeRequestDto {
	
	private int id;
	
	@NotNull
	@NotBlank
	@Size(min=2,max=10,message = "enter proper name between 2 and 4")
	//@Size(min=2,max=4)
	//@Email
	private String name;
	
	@PositiveOrZero
	private int sal;
	private int rate;
	
	public EmployeeRequestDto() {
	}

	public EmployeeRequestDto(int id, String name, int sal, int rate) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
		this.rate = rate;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSal() {
		return sal;
	}

	public void setSal(int sal) {
		this.sal = sal;
	}

	public int getRate() {
		return rate;
	}

	public void setRate(int rate) {
		this.rate = rate;
	}
	
}
