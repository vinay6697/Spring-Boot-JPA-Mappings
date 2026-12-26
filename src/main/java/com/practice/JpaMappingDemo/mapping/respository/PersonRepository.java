package com.practice.JpaMappingDemo.mapping.respository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.practice.JpaMappingDemo.mapping.dto.PersonDTO;
import com.practice.JpaMappingDemo.mapping.entity.Person;
import com.practice.JpaMappingDemo.mapping.projection.PersonProjection;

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
	
	//find person by passportNumber
	Person findByPassport_PassportNumber(String passportNumber);
	
	//find person by bankName
	Person findDistinctByBankAccounts_BankNameIgnoreCase(String bankName);
	
	
	//find person above the given age
	@Query("SELECT p FROM Person p WHERE p.age>:age")
	List<Person> findPersonAboveAge(@Param("age") Integer age);
	
	@Modifying
	@Query("UPDATE Person p set p.age=:age WHERE p.id=:id")
	int updateAge(int age,int id);
	
	@Modifying
	@Query("DELETE BankAccount b WHERE b.bankName=:bankName")
	int deleteByBankAccount(@Param("bankName") String name);
	
	//find person by bank name
	@Query("SELECT DISTINCT p FROM Person p JOIN p.bankAccounts b WHERE b.bankName=:bankName")
	List<Person> findPersonsByBankName(@Param("bankName") String name);
	
	@Query("SELECT p FROM Person p LEFT JOIN p.bankAccounts b WHERE b.id is NULL")
	List<Person> findPersonWithoutBankAccount();
	
	@Query("SELECT p FROM Person p LEFT JOIN p.courses c WHERE c.id is NULL")
	List<Person> findPeronWithoutCourse();
	
	
	//to fetch only the required fields from the Database directly using interface based projetion
	@Query("SELECT p.name AS name ,p.age as age FROM Person p")
	List<PersonProjection> fetchPersonNameAndAge();
	
	//to fetch only the required fields from the database directly using class based project
	@Query("SELECT new com.practice.JpaMappingDemo.mapping.dto.PersonDTO(name,age) FROM Person p")
	List<PersonDTO> findPersonDetails();
	
	//dynamic projection
	<T> List<T> findByAge(Integer age,Class<T> type);
	
	//update by age
	@Modifying(clearAutomatically = true,flushAutomatically = true)
	@Query("UPDATE Person p SET p.age=:age WHERE p.id=:id")
	int updateByAge(@Param("id")int id,@Param("age") int age); 
}
