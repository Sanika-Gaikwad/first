package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.dao.EmpDao;
import com.nt.dto.EmployeeRequestDto;
import com.nt.dto.EmployeeResponseDto;
import com.nt.entity.Employee;
import com.nt.mapper.EmployeeMapper;


public class EmpServiceImpl implements EmpService {

	@Autowired
	private EmpDao dao;

	@Autowired
	private EmployeeMapper mapper;

	public List<EmployeeResponseDto> getAllRecords() {
		List<Employee> list = dao.findAll();
		List<EmployeeResponseDto> dtos = mapper.toDtoList(list);
		return dtos;
	}

	public EmployeeResponseDto getById(int id) {
		Optional<Employee> opt = dao.findById(id);
		Employee e = opt.get();
		EmployeeResponseDto dto = mapper.toDto(e);
		return dto;
	}

	public void add(EmployeeRequestDto dto) {
		Employee e = mapper.toEntity(dto);
		dao.save(e);
	}

	public void deleteRecordById(int id) {
		dao.deleteById(id);
	}

	public void deleteAllRecords() {
		dao.deleteAll();
	}

	public void update(EmployeeRequestDto dto) {
		Employee e = mapper.toEntity(dto);
		dao.save(e);

	}

	public List<EmployeeResponseDto> recordBySalary(int sal) {
		List<Employee> list = dao.findBySal(sal);
		List<EmployeeResponseDto> dtos = mapper.toDtoList(list);
		return dtos;
	}

}
