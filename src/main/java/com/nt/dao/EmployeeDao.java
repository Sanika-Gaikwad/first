package com.nt.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.Employees;

@Repository
public interface EmployeeDao extends CrudRepository<Employees, Integer> {

}
