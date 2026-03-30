package com.example.superheros.service;

import java.util.List;
import java.util.Optional;

import com.example.superheros.dto.SuperHeroRequest;
import com.example.superheros.dto.SuperheroResponse;
import com.example.superheros.entity.SuperHeros;

public interface SuperherosService {

	SuperheroResponse createHero(SuperHeroRequest heroRequest);
	
	List<SuperheroResponse> getAll();
	
	SuperheroResponse getById(Long id);

	void delete(Long id);
	SuperheroResponse updateHero(Long id,SuperHeroRequest heroRequest);

	
	List<SuperheroResponse> findByUniverse(String universe);


	List<SuperheroResponse> findByUniverseAndPower(String universe,String power);
	
	List<SuperheroResponse> findByNameContaining(String keyword);
	
	List<SuperheroResponse> findByUniverseIgnoreCase(String universe);
	

}
