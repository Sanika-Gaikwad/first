package com.nt.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.Employee;

@Repository
public interface EmpDao extends CrudRepository<Employee, Integer>{
	
	List<Employee> findAll();

	//JPQL
	@Query(value = "select e from Employee e where e.sal=:s")
	//@Query(value = "select * from emp where sal=?",nativeQuery = true)
	List<Employee> findBySal(int s);
	
	List<Employee> findBySalGreaterThan(int sal);
	
	List<Employee> findByNameAndSal(String n,int s);

}

