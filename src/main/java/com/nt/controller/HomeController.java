package com.nt.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.InvalidIdException;
import com.nt.dto.EmployeeRequestDto;
import com.nt.dto.EmployeeResponseDto;
import com.nt.service.EmpService;

@CrossOrigin("*")
@RestController
@RequestMapping("/employees")
public class HomeController {
	
	@Autowired
	private EmpService service;
	
	@GetMapping("/sal/{sal}")
	public List<EmployeeResponseDto> recordBySalary(@PathVariable int sal){
		List<EmployeeResponseDto> list = service.recordBySalary(sal);
		return list;
	}
	
	@DeleteMapping
	public String deleteAllRecords() {
		service.deleteAllRecords();
		return "deleted";
	}
	
	@DeleteMapping("/id/{id}")
	public String deleteRecordById(@PathVariable int id) {
		service.deleteRecordById(id);
		return "deleted";
	}
	//employees/add
	@PostMapping(consumes = "application/xml")
	public ResponseEntity<String> add(@Valid @RequestBody EmployeeRequestDto dto) {
		service.add(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body("added");
	}
	
	@PutMapping
	public String update(@RequestBody EmployeeRequestDto dto) {
		service.update(dto);
		return "added";
	}
	
	//employees
	@GetMapping
	public ResponseEntity<List<EmployeeResponseDto>> getAllRecords(){
		List<EmployeeResponseDto> list = service.getAllRecords();
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(list);
	}

	@GetMapping(value = "/id/{id}", produces="application/xml")
	public ResponseEntity<EmployeeResponseDto> getById(@PathVariable int id) {
		if (id<0) {
			throw new  InvalidIdException();
		}
		EmployeeResponseDto e =  service.getById(id);
		return ResponseEntity.status(HttpStatus.OK).body(e);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}