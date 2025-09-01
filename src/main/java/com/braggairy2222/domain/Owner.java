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
@Table(name="owners")
@Getter @Setter @NoArgsConstructor
public class Owner {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="owner_id")
	private Integer ownerId;
    
  	@Column(name="owner_name")
	private String ownerName;
    
  	@Column(name="owner_email")
	private String ownerEmail;
    
  	@Column(name="owner_phone_number")
	private String ownerPhoneNumber;
    
	




}
