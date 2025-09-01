package com.braggairy2222.dao;

import java.util.List;

import com.braggairy2222.dao.GenericDAO;
import com.braggairy2222.domain.Owner;





public interface OwnerDAO extends GenericDAO<Owner, Integer> {
  
	List<Owner> findAll();
	






}


