package com.braggairy2222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy2222.domain.Owner;
import com.braggairy2222.dto.OwnerDTO;
import com.braggairy2222.dto.OwnerSearchDTO;
import com.braggairy2222.dto.OwnerPageDTO;
import com.braggairy2222.dto.OwnerConvertCriteriaDTO;
import com.braggairy2222.service.GenericService;
import com.braggairy2222.dto.common.RequestDTO;
import com.braggairy2222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface OwnerService extends GenericService<Owner, Integer> {

	List<Owner> findAll();

	ResultDTO addOwner(OwnerDTO ownerDTO, RequestDTO requestDTO);

	ResultDTO updateOwner(OwnerDTO ownerDTO, RequestDTO requestDTO);

    Page<Owner> getAllOwners(Pageable pageable);

    Page<Owner> getAllOwners(Specification<Owner> spec, Pageable pageable);

	ResponseEntity<OwnerPageDTO> getOwners(OwnerSearchDTO ownerSearchDTO);
	
	List<OwnerDTO> convertOwnersToOwnerDTOs(List<Owner> owners, OwnerConvertCriteriaDTO convertCriteria);

	OwnerDTO getOwnerDTOById(Integer ownerId);







}





