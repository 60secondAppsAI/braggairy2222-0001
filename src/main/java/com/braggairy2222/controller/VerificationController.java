package com.braggairy2222.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggairy2222.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggairy2222.domain.Verification;
import com.braggairy2222.dto.VerificationDTO;
import com.braggairy2222.dto.VerificationSearchDTO;
import com.braggairy2222.dto.VerificationPageDTO;
import com.braggairy2222.service.VerificationService;
import com.braggairy2222.dto.common.RequestDTO;
import com.braggairy2222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/verification")
@RestController
public class VerificationController {

	private final static Logger logger = LoggerFactory.getLogger(VerificationController.class);

	@Autowired
	VerificationService verificationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Verification> getAll() {

		List<Verification> verifications = verificationService.findAll();
		
		return verifications;	
	}

	@GetMapping(value = "/{verificationId}")
	@ResponseBody
	public VerificationDTO getVerification(@PathVariable Integer verificationId) {
		
		return (verificationService.getVerificationDTOById(verificationId));
	}

 	@RequestMapping(value = "/addVerification", method = RequestMethod.POST)
	public ResponseEntity<?> addVerification(@RequestBody VerificationDTO verificationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = verificationService.addVerification(verificationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/verifications")
	public ResponseEntity<VerificationPageDTO> getVerifications(VerificationSearchDTO verificationSearchDTO) {
 
		return verificationService.getVerifications(verificationSearchDTO);
	}	

	@RequestMapping(value = "/updateVerification", method = RequestMethod.POST)
	public ResponseEntity<?> updateVerification(@RequestBody VerificationDTO verificationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = verificationService.updateVerification(verificationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
