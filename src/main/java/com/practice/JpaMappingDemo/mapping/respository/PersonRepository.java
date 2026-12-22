package com.practice.JpaMappingDemo.mapping.respository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.practice.JpaMappingDemo.mapping.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Integer>{
	
	@Query("SELECT DISTINCT p FROM Person p LEFT JOIN FETCH p.courses")
	List<Person> findAllWithCourses();
	
	@EntityGraph(attributePaths = {"passport","courses"})
	List<Person> findAll();
	
	Slice<Person> findAllBy(Pageable pageable);
	
	List<Person> findByName(String name);
	
	List<Person> findByAgeBetween(Integer minAge,Integer maxAge);
	
	List<Person> findPersonByNameIgnoreCase(String name);
	
	List<Person> findPersonByNameAndAge(String name,int age);
	
	boolean existsByNameIgnoreCase(String name);
	
	long countByNameIgnoreCase(String name);

}
