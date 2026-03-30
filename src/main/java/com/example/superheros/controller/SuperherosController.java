package com.example.superheros.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.superheros.dto.SuperHeroRequest;
import com.example.superheros.dto.SuperheroResponse;
import com.example.superheros.service.SuperherosService;

@CrossOrigin
@RestController
@RequestMapping("/superheros")
public class SuperherosController {

	private final SuperherosService service;
	
	
	
	public SuperherosController(SuperherosService service) {
		super();
		this.service = service;
	}



	@PostMapping
	public ResponseEntity<SuperheroResponse> create(@RequestBody SuperHeroRequest request){

		
		return ResponseEntity.status(HttpStatus.CREATED).body(service.createHero(request));
		
	}

	@GetMapping
	public ResponseEntity<List<SuperheroResponse>> getAll(){

		return ResponseEntity.ok(service.getAll());
		
	}


	@GetMapping("/{id}")
	public ResponseEntity<SuperheroResponse> getById(@PathVariable Long id){

		return ResponseEntity.ok(service.getById(id));
					
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){

		service.delete(id);
		return ResponseEntity.noContent().build();
					
	}	

	

	@PutMapping("/{id}")
	public ResponseEntity<SuperheroResponse> update(@RequestBody SuperHeroRequest request, @PathVariable Long id){


		SuperheroResponse response= service.updateHero(id, request);
		
		return  response !=null
				
				?ResponseEntity.ok(response)
						:ResponseEntity.notFound().build();
					
	}

	
	//get by universe
	
	@GetMapping("/universe/{universe}")
	public ResponseEntity<List<SuperheroResponse>> getByUniverse(@PathVariable String universe){

		return ResponseEntity.ok(
				service.findByUniverse(universe));
					
	}
	
	
	@GetMapping("/universe/{universe}/power/{power}")
	public ResponseEntity<List<SuperheroResponse>> getByUniverseAndPower(@PathVariable String universe, @PathVariable String power){

		return ResponseEntity.ok(
				service.findByUniverseAndPower(universe,power));
					
	}
	
	

	@GetMapping("/search/{keyword}")
	public ResponseEntity<List<SuperheroResponse>> getByName(@PathVariable String keyword){

		return ResponseEntity.ok(
				service.findByNameContaining(keyword));
					
	}

	@GetMapping("/universe/ig/{universe}")
	public ResponseEntity<List<SuperheroResponse>> getByUniverseIg(@PathVariable String universe){

		return ResponseEntity.ok(
				service.findByUniverseIgnoreCase(universe));
					
	}

	
	
	
}
