package com.example.superheros.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.superheros.entity.SuperHeros;


public interface SuperherosRepository extends JpaRepository<SuperHeros, Long>{

	// find superheros by universe 
	@Query("select s from SuperHeros s where s.universe= :universe")
	List<SuperHeros> searchUniverse(@Param("universe") String universe);
	
	
	@Query("select s from SuperHeros s where s.universe= :universe AND s.power=:power")
	List<SuperHeros> UniverseAndPower(@Param("universe") String universe,@Param("power") String power);
	
	List<SuperHeros> findByNameContaining(String keyword);
	
	@Query("select s from SuperHeros s where LOWER(s.universe) LIKE LOWER(CONCAT('%',:universe,'%'))")
	List<SuperHeros> UniverseIgnoreCase(String universe);

	

}
