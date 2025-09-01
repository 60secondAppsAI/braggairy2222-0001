package com.braggairy2222.dao;

import java.util.List;

import com.braggairy2222.dao.GenericDAO;
import com.braggairy2222.domain.Inquiry;





public interface InquiryDAO extends GenericDAO<Inquiry, Integer> {
  
	List<Inquiry> findAll();
	






}


