package com.braggairy2222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy2222.domain.Inquiry;
import com.braggairy2222.dto.InquiryDTO;
import com.braggairy2222.dto.InquirySearchDTO;
import com.braggairy2222.dto.InquiryPageDTO;
import com.braggairy2222.dto.InquiryConvertCriteriaDTO;
import com.braggairy2222.service.GenericService;
import com.braggairy2222.dto.common.RequestDTO;
import com.braggairy2222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface InquiryService extends GenericService<Inquiry, Integer> {

	List<Inquiry> findAll();

	ResultDTO addInquiry(InquiryDTO inquiryDTO, RequestDTO requestDTO);

	ResultDTO updateInquiry(InquiryDTO inquiryDTO, RequestDTO requestDTO);

    Page<Inquiry> getAllInquirys(Pageable pageable);

    Page<Inquiry> getAllInquirys(Specification<Inquiry> spec, Pageable pageable);

	ResponseEntity<InquiryPageDTO> getInquirys(InquirySearchDTO inquirySearchDTO);
	
	List<InquiryDTO> convertInquirysToInquiryDTOs(List<Inquiry> inquirys, InquiryConvertCriteriaDTO convertCriteria);

	InquiryDTO getInquiryDTOById(Integer inquiryId);







}





