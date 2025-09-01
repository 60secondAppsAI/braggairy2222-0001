package com.braggairy2222.dao;

import java.util.List;

import com.braggairy2222.dao.GenericDAO;
import com.braggairy2222.domain.Verification;





public interface VerificationDAO extends GenericDAO<Verification, Integer> {
  
	List<Verification> findAll();
	






}


