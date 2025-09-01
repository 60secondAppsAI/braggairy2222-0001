package com.braggairy2222.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class VerificationPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<VerificationDTO> verifications;
}





