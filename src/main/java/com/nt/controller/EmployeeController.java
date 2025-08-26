package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Employees;
import com.nt.service.EmployeeService;

@RestController
@RequestMapping("/employes")
public class EmployeeController {

	@Autowired
	private EmployeeService service;
	
	@PostMapping
	public String add(@RequestBody Employees e) {
		service.add(e);
		return "Added";
		
	}
	
}
