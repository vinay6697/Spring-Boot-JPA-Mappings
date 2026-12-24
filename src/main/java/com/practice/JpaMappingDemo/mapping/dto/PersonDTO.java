package com.practice.JpaMappingDemo.mapping.dto;

public class PersonDTO {
	
	private String name;
	private Integer age;
	
	
	public PersonDTO(String name, Integer age) {
		System.out.println("Constructor called for :"+name);
		this.name = name;
		this.age = age;
	}

	//Getters and Setters
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}


	public Integer getAge() {
		return age;
	}


	public void setAge(Integer age) {
		this.age = age;
	}
}
