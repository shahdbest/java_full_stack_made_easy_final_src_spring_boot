package com.example.superheros.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.superheros.dto.SuperHeroRequest;
import com.example.superheros.dto.SuperheroResponse;
import com.example.superheros.entity.SuperHeros;
import com.example.superheros.exceptions.ResourceNotFoundException;
import com.example.superheros.repository.SuperherosRepository;

@Service
public class SuperherosImpl implements SuperherosService{

	

	
	final SuperherosRepository repository;
	
	public SuperherosImpl(SuperherosRepository repository) {
		super();
		this.repository = repository;
	}

	private SuperheroResponse toResponse(SuperHeros heros) {
		return new SuperheroResponse(
			heros.getName(),
			heros.getPower(),
			heros.getUniverse(),
			heros.getId()
				);
		
	}
	
	

	@Override
	public SuperheroResponse createHero(SuperHeroRequest heroRequest) {
		
		SuperHeros hero=new SuperHeros();
		
		hero.setName(heroRequest.getName());
		hero.setPower(heroRequest.getPower());
		hero.setUniverse(heroRequest.getUniverse());
		
	//	SuperHeros savedHero=repository.save(hero);;
		
		//SuperheroResponse response=new SuperheroResponse(savedHero.getName(), savedHero.getPower(), savedHero.getUniverse(), savedHero.getId());
		return toResponse(repository.save(hero));
	}


	@Override
	public List<SuperheroResponse> getAll() {
	
		return repository.findAll().stream()
				.map(this::toResponse).toList();
	
	}
	
	@Override
	public SuperheroResponse getById(Long id) {
	
		//return Optional.of(toResponse(repository.getById(id)));
	
		return repository.findById(id).
				map(this::toResponse).
				orElseThrow(()-> new ResourceNotFoundException("Super Hero Not found for the given Id"));
		
	}
	
	@Override
	public void delete(Long id) {
		SuperHeros hero=repository.findById(id).
		orElseThrow(()-> new ResourceNotFoundException("Super Hero Not found for the given Id"));

		repository.delete(hero);
	}
	
	@Override
	public SuperheroResponse updateHero(Long id, SuperHeroRequest heroRequest) {
		
		return repository.findById(id).map(
				old->
				{
				old.setName(heroRequest.getName());
				old.setPower(heroRequest.getPower());
				old.setUniverse(heroRequest.getUniverse());
				return toResponse(repository.save(old));
				
				}).orElse(null);
		

	}

	
	public List<SuperheroResponse> findByUniverse(String universe){
		
		return repository.searchUniverse(universe)
		.stream().map(this::toResponse).toList();
	}

	@Override
	public List<SuperheroResponse> findByUniverseAndPower(String universe, String power) {
		
		return repository.UniverseAndPower(universe,power)
				.stream().map(this::toResponse).toList();
	}

	@Override
	public List<SuperheroResponse> findByNameContaining(String keyword) {

		 return repository.findByNameContaining(keyword)
				.stream().map(this::toResponse).toList();
	}

	@Override
	public List<SuperheroResponse> findByUniverseIgnoreCase(String universe) {
		return repository.UniverseIgnoreCase(universe)
				.stream().map(this::toResponse).toList();
	}
}
