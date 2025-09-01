package com.braggairy2222.dao;

import java.util.List;

import com.braggairy2222.dao.GenericDAO;
import com.braggairy2222.domain.Payment;





public interface PaymentDAO extends GenericDAO<Payment, Integer> {
  
	List<Payment> findAll();
	






}


