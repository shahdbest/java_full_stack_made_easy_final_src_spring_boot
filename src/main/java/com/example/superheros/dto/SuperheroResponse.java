package com.example.superheros.dto;

public class SuperheroResponse {

	String name;
	String power;
	String universe;
	Long id;
	public SuperheroResponse() {
		// TODO Auto-generated constructor stub
	}
	public SuperheroResponse(String name, String power, String universe, Long id) {
		super();
		this.name = name;
		this.power = power;
		this.universe = universe;
		this.id = id;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPower() {
		return power;
	}
	public void setPower(String power) {
		this.power = power;
	}
	public String getUniverse() {
		return universe;
	}
	public void setUniverse(String universe) {
		this.universe = universe;
	}


}
