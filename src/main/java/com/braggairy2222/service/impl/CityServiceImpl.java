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
import com.braggairy2222.dao.CityDAO;
import com.braggairy2222.domain.City;
import com.braggairy2222.dto.CityDTO;
import com.braggairy2222.dto.CitySearchDTO;
import com.braggairy2222.dto.CityPageDTO;
import com.braggairy2222.dto.CityConvertCriteriaDTO;
import com.braggairy2222.dto.common.RequestDTO;
import com.braggairy2222.dto.common.ResultDTO;
import com.braggairy2222.service.CityService;
import com.braggairy2222.util.ControllerUtils;





@Service
public class CityServiceImpl extends GenericServiceImpl<City, Integer> implements CityService {

    private final static Logger logger = LoggerFactory.getLogger(CityServiceImpl.class);

	@Autowired
	CityDAO cityDao;

	


	@Override
	public GenericDAO<City, Integer> getDAO() {
		return (GenericDAO<City, Integer>) cityDao;
	}
	
	public List<City> findAll () {
		List<City> citys = cityDao.findAll();
		
		return citys;	
		
	}

	public ResultDTO addCity(CityDTO cityDTO, RequestDTO requestDTO) {

		City city = new City();

		city.setCityId(cityDTO.getCityId());


		city.setCityName(cityDTO.getCityName());


		city.setCityCountry(cityDTO.getCityCountry());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		city = cityDao.save(city);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<City> getAllCitys(Pageable pageable) {
		return cityDao.findAll(pageable);
	}

	public Page<City> getAllCitys(Specification<City> spec, Pageable pageable) {
		return cityDao.findAll(spec, pageable);
	}

	public ResponseEntity<CityPageDTO> getCitys(CitySearchDTO citySearchDTO) {
	
			Integer cityId = citySearchDTO.getCityId(); 
 			String cityName = citySearchDTO.getCityName(); 
 			String cityCountry = citySearchDTO.getCityCountry(); 
 			String sortBy = citySearchDTO.getSortBy();
			String sortOrder = citySearchDTO.getSortOrder();
			String searchQuery = citySearchDTO.getSearchQuery();
			Integer page = citySearchDTO.getPage();
			Integer size = citySearchDTO.getSize();

	        Specification<City> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, cityId, "cityId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, cityName, "cityName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, cityCountry, "cityCountry"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("cityName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("cityCountry")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<City> citys = this.getAllCitys(spec, pageable);
		
		//System.out.println(String.valueOf(citys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(citys.getTotalPages()));
		
		List<City> citysList = citys.getContent();
		
		CityConvertCriteriaDTO convertCriteria = new CityConvertCriteriaDTO();
		List<CityDTO> cityDTOs = this.convertCitysToCityDTOs(citysList,convertCriteria);
		
		CityPageDTO cityPageDTO = new CityPageDTO();
		cityPageDTO.setCitys(cityDTOs);
		cityPageDTO.setTotalElements(citys.getTotalElements());
		return ResponseEntity.ok(cityPageDTO);
	}

	public List<CityDTO> convertCitysToCityDTOs(List<City> citys, CityConvertCriteriaDTO convertCriteria) {
		
		List<CityDTO> cityDTOs = new ArrayList<CityDTO>();
		
		for (City city : citys) {
			cityDTOs.add(convertCityToCityDTO(city,convertCriteria));
		}
		
		return cityDTOs;

	}
	
	public CityDTO convertCityToCityDTO(City city, CityConvertCriteriaDTO convertCriteria) {
		
		CityDTO cityDTO = new CityDTO();
		
		cityDTO.setCityId(city.getCityId());

	
		cityDTO.setCityName(city.getCityName());

	
		cityDTO.setCityCountry(city.getCityCountry());

	

		
		return cityDTO;
	}

	public ResultDTO updateCity(CityDTO cityDTO, RequestDTO requestDTO) {
		
		City city = cityDao.getById(cityDTO.getCityId());

		city.setCityId(ControllerUtils.setValue(city.getCityId(), cityDTO.getCityId()));

		city.setCityName(ControllerUtils.setValue(city.getCityName(), cityDTO.getCityName()));

		city.setCityCountry(ControllerUtils.setValue(city.getCityCountry(), cityDTO.getCityCountry()));



        city = cityDao.save(city);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CityDTO getCityDTOById(Integer cityId) {
	
		City city = cityDao.getById(cityId);
			
		
		CityConvertCriteriaDTO convertCriteria = new CityConvertCriteriaDTO();
		return(this.convertCityToCityDTO(city,convertCriteria));
	}







}
