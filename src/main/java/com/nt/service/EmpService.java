package com.nt.service;

import java.util.List;

import com.nt.dto.EmployeeRequestDto;
import com.nt.dto.EmployeeResponseDto;
import com.nt.entity.Employee;

public interface EmpService {
	
	public List<EmployeeResponseDto> getAllRecords();

	public EmployeeResponseDto getById(int id);

	public void add(EmployeeRequestDto e);

	public void deleteRecordById(int id);

	public void deleteAllRecords();

	public void update(EmployeeRequestDto dto);

	public List<EmployeeResponseDto> recordBySalary(int sal);
}
