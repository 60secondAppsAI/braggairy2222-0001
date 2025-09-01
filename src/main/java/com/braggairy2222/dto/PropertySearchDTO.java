package com.braggairy2222.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PropertySearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer propertyId;
	
	private String propertyName;
	
	private String propertyAddress;
	
	private String propertyCity;
	
	private String propertyCountry;
	
	private String propertyDescription;
	
}
