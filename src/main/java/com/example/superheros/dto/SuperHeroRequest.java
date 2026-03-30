package com.example.superheros.dto;

public class SuperHeroRequest {

	String name;
	String power;
	String universe;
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

	public SuperHeroRequest() {
		// TODO Auto-generated constructor stub
	}
	public SuperHeroRequest(String name, String power, String universe) {
		super();
		this.name = name;
		this.power = power;
		this.universe = universe;
	}
	

}
