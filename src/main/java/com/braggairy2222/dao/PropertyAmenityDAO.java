package com.braggairy2222.dao;

import java.util.List;

import com.braggairy2222.dao.GenericDAO;
import com.braggairy2222.domain.PropertyAmenity;





public interface PropertyAmenityDAO extends GenericDAO<PropertyAmenity, Integer> {
  
	List<PropertyAmenity> findAll();
	






}


