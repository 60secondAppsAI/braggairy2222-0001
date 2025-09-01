package com.braggairy2222.dao;

import java.util.List;

import com.braggairy2222.dao.GenericDAO;
import com.braggairy2222.domain.Promotion;





public interface PromotionDAO extends GenericDAO<Promotion, Integer> {
  
	List<Promotion> findAll();
	






}


