package com.braggairy2222.dao;

import java.util.List;

import com.braggairy2222.dao.GenericDAO;
import com.braggairy2222.domain.Wishlist;





public interface WishlistDAO extends GenericDAO<Wishlist, Integer> {
  
	List<Wishlist> findAll();
	






}


