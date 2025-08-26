package com.nt.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.nt.dto.EmployeeRequestDto;
import com.nt.dto.EmployeeResponseDto;
import com.nt.entity.Employee;

@Component
public class EmployeeMapper {
	
	public Employee toEntity(EmployeeRequestDto dto) {
		return new Employee(dto.getId(), dto.getName(), dto.getSal());
	}
	
	public EmployeeResponseDto toDto(Employee e) {
		EmployeeResponseDto dto = new EmployeeResponseDto();
		dto.seteId(e.getId());
		dto.seteName(e.getName());
		dto.seteSal(e.getSal());
		return dto;
	}
	
	public List<EmployeeResponseDto> toDtoList(List<Employee> list){
		List<EmployeeResponseDto> dtos = new ArrayList<>();
		for(Employee e : list) {
			EmployeeResponseDto dto =toDto(e);
			dtos.add(dto);
		}
		return dtos;
	}
}
