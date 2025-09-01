package com.braggairy2222.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggairy2222.dao.GenericDAO;
import com.braggairy2222.service.GenericService;
import com.braggairy2222.service.impl.GenericServiceImpl;
import com.braggairy2222.dao.VerificationDAO;
import com.braggairy2222.domain.Verification;
import com.braggairy2222.dto.VerificationDTO;
import com.braggairy2222.dto.VerificationSearchDTO;
import com.braggairy2222.dto.VerificationPageDTO;
import com.braggairy2222.dto.VerificationConvertCriteriaDTO;
import com.braggairy2222.dto.common.RequestDTO;
import com.braggairy2222.dto.common.ResultDTO;
import com.braggairy2222.service.VerificationService;
import com.braggairy2222.util.ControllerUtils;





@Service
public class VerificationServiceImpl extends GenericServiceImpl<Verification, Integer> implements VerificationService {

    private final static Logger logger = LoggerFactory.getLogger(VerificationServiceImpl.class);

	@Autowired
	VerificationDAO verificationDao;

	


	@Override
	public GenericDAO<Verification, Integer> getDAO() {
		return (GenericDAO<Verification, Integer>) verificationDao;
	}
	
	public List<Verification> findAll () {
		List<Verification> verifications = verificationDao.findAll();
		
		return verifications;	
		
	}

	public ResultDTO addVerification(VerificationDTO verificationDTO, RequestDTO requestDTO) {

		Verification verification = new Verification();

		verification.setVerificationId(verificationDTO.getVerificationId());


		verification.setVerificationType(verificationDTO.getVerificationType());


		verification.setVerificationStatus(verificationDTO.getVerificationStatus());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		verification = verificationDao.save(verification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Verification> getAllVerifications(Pageable pageable) {
		return verificationDao.findAll(pageable);
	}

	public Page<Verification> getAllVerifications(Specification<Verification> spec, Pageable pageable) {
		return verificationDao.findAll(spec, pageable);
	}

	public ResponseEntity<VerificationPageDTO> getVerifications(VerificationSearchDTO verificationSearchDTO) {
	
			Integer verificationId = verificationSearchDTO.getVerificationId(); 
 			String verificationType = verificationSearchDTO.getVerificationType(); 
 			String verificationStatus = verificationSearchDTO.getVerificationStatus(); 
 			String sortBy = verificationSearchDTO.getSortBy();
			String sortOrder = verificationSearchDTO.getSortOrder();
			String searchQuery = verificationSearchDTO.getSearchQuery();
			Integer page = verificationSearchDTO.getPage();
			Integer size = verificationSearchDTO.getSize();

	        Specification<Verification> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, verificationId, "verificationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, verificationType, "verificationType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, verificationStatus, "verificationStatus"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("verificationType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("verificationStatus")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Verification> verifications = this.getAllVerifications(spec, pageable);
		
		//System.out.println(String.valueOf(verifications.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(verifications.getTotalPages()));
		
		List<Verification> verificationsList = verifications.getContent();
		
		VerificationConvertCriteriaDTO convertCriteria = new VerificationConvertCriteriaDTO();
		List<VerificationDTO> verificationDTOs = this.convertVerificationsToVerificationDTOs(verificationsList,convertCriteria);
		
		VerificationPageDTO verificationPageDTO = new VerificationPageDTO();
		verificationPageDTO.setVerifications(verificationDTOs);
		verificationPageDTO.setTotalElements(verifications.getTotalElements());
		return ResponseEntity.ok(verificationPageDTO);
	}

	public List<VerificationDTO> convertVerificationsToVerificationDTOs(List<Verification> verifications, VerificationConvertCriteriaDTO convertCriteria) {
		
		List<VerificationDTO> verificationDTOs = new ArrayList<VerificationDTO>();
		
		for (Verification verification : verifications) {
			verificationDTOs.add(convertVerificationToVerificationDTO(verification,convertCriteria));
		}
		
		return verificationDTOs;

	}
	
	public VerificationDTO convertVerificationToVerificationDTO(Verification verification, VerificationConvertCriteriaDTO convertCriteria) {
		
		VerificationDTO verificationDTO = new VerificationDTO();
		
		verificationDTO.setVerificationId(verification.getVerificationId());

	
		verificationDTO.setVerificationType(verification.getVerificationType());

	
		verificationDTO.setVerificationStatus(verification.getVerificationStatus());

	

		
		return verificationDTO;
	}

	public ResultDTO updateVerification(VerificationDTO verificationDTO, RequestDTO requestDTO) {
		
		Verification verification = verificationDao.getById(verificationDTO.getVerificationId());

		verification.setVerificationId(ControllerUtils.setValue(verification.getVerificationId(), verificationDTO.getVerificationId()));

		verification.setVerificationType(ControllerUtils.setValue(verification.getVerificationType(), verificationDTO.getVerificationType()));

		verification.setVerificationStatus(ControllerUtils.setValue(verification.getVerificationStatus(), verificationDTO.getVerificationStatus()));



        verification = verificationDao.save(verification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public VerificationDTO getVerificationDTOById(Integer verificationId) {
	
		Verification verification = verificationDao.getById(verificationId);
			
		
		VerificationConvertCriteriaDTO convertCriteria = new VerificationConvertCriteriaDTO();
		return(this.convertVerificationToVerificationDTO(verification,convertCriteria));
	}







}
