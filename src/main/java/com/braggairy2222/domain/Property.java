package com.braggairy2222.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="propertys")
@Getter @Setter @NoArgsConstructor
public class Property {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="property_id")
	private Integer propertyId;
    
  	@Column(name="property_name")
	private String propertyName;
    
  	@Column(name="property_address")
	private String propertyAddress;
    
  	@Column(name="property_city")
	private String propertyCity;
    
  	@Column(name="property_country")
	private String propertyCountry;
    
  	@Column(name="property_description")
	private String propertyDescription;
    
	




}
