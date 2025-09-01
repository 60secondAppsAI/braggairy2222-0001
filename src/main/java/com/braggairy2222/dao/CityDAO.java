package com.braggairy2222.dao;

import java.util.List;

import com.braggairy2222.dao.GenericDAO;
import com.braggairy2222.domain.City;





public interface CityDAO extends GenericDAO<City, Integer> {
  
	List<City> findAll();
	






}


