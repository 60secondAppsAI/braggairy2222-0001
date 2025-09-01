package com.braggairy2222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy2222.domain.Verification;
import com.braggairy2222.dto.VerificationDTO;
import com.braggairy2222.dto.VerificationSearchDTO;
import com.braggairy2222.dto.VerificationPageDTO;
import com.braggairy2222.dto.VerificationConvertCriteriaDTO;
import com.braggairy2222.service.GenericService;
import com.braggairy2222.dto.common.RequestDTO;
import com.braggairy2222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface VerificationService extends GenericService<Verification, Integer> {

	List<Verification> findAll();

	ResultDTO addVerification(VerificationDTO verificationDTO, RequestDTO requestDTO);

	ResultDTO updateVerification(VerificationDTO verificationDTO, RequestDTO requestDTO);

    Page<Verification> getAllVerifications(Pageable pageable);

    Page<Verification> getAllVerifications(Specification<Verification> spec, Pageable pageable);

	ResponseEntity<VerificationPageDTO> getVerifications(VerificationSearchDTO verificationSearchDTO);
	
	List<VerificationDTO> convertVerificationsToVerificationDTOs(List<Verification> verifications, VerificationConvertCriteriaDTO convertCriteria);

	VerificationDTO getVerificationDTOById(Integer verificationId);







}





