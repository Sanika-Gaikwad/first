package com.nt.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.Address;

@Repository
public interface AddressDao extends CrudRepository<Address, Integer>{

}
