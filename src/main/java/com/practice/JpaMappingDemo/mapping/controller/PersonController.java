package com.practice.JpaMappingDemo.mapping.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practice.JpaMappingDemo.mapping.dto.PersonDTO;
import com.practice.JpaMappingDemo.mapping.entity.BankAccount;
import com.practice.JpaMappingDemo.mapping.entity.Course;
import com.practice.JpaMappingDemo.mapping.entity.Passport;
import com.practice.JpaMappingDemo.mapping.entity.Person;
import com.practice.JpaMappingDemo.mapping.projection.PersonProjection;
import com.practice.JpaMappingDemo.mapping.service.BankAccountService;
import com.practice.JpaMappingDemo.mapping.service.PersonService;
import com.practice.JpaMappingDemo.mapping.projection.PersonNameProjection;

@RestController
@RequestMapping("/person")
public class PersonController {
	
	@Autowired
	private PersonService personService;
	
	@Autowired
	private BankAccountService bankAccountService;

	@PostMapping("/save")
	public Person savePerson(@RequestBody Person person)
	{
		return personService.savePerson(person);
	}
	
	@PutMapping("/update")
	public Person updatePerson(@RequestBody Person person)
	{
		System.out.println(person.getId());
		System.out.println(person.getPassport().getId());
		return personService.updatePerson(person);
	}
	
	@DeleteMapping("/delete/{personId}")
	public String deletePerson(@PathVariable(name = "personId") int id)
	{
		return personService.deletePerson(id);
	}
	
	@GetMapping("/refresh/{id}")
	public void refreshPerson(@PathVariable int id)
	{
		personService.refreshPerson(id);
	}
	
	@GetMapping("/get/{id}")
	public Person getPerson(@PathVariable int id)
	{
		Person person=personService.getPerson(id);
		return person;
	}
	
	@GetMapping("/getPassport/{id}")
	public Passport findPassportById(@PathVariable int id)
	{
		return personService.findPasssport(id);
	}
	
	//get passport by person id
	@GetMapping("/findPassportByPersonId/{id}")
	public Passport findPassportByPersonId(@PathVariable int id)
	{
		return personService.findPassportByPersonId(id);
	}
	
	//get person by passport id
	@GetMapping("/getPersonByPassportId/{id}")
	public Person findPersonByPassportId(@PathVariable int id)
	{
		return personService.findPersonByPassportId(id);
	}
	
	//fetch bank accounts belonging to a person
	@GetMapping("/accounts/{id}")
	public List<BankAccount> fetchAllAccounts(@PathVariable  int id)
	{
		return personService.getAllAccounts(id);
	}
	
	//add existing person to the new bankAccount
	@PostMapping("/{id}/accounts")
	public BankAccount addExistingPersonToNewBankAccount(@PathVariable  int id,@RequestBody  BankAccount bankAccount)
	{
		Person person=personService.getPerson(id);
		return bankAccountService.saveBankAccountToExistingPerson(person,bankAccount);
	}
	
	//change the person name and account details 
	@PutMapping("/{id}")
	public Person getAndUpdatePerson(@PathVariable int id,@RequestBody Person person)
	{
		return personService.getAndUpdateAccount(id, person);
	}
	
	//delete the person details
	@DeleteMapping("{id}/accounts/{bankAccountId}")
	public Person deletePerson(@PathVariable  int id,@PathVariable int bankAccountId)
	{
		System.out.println("hello");
		return personService.removeBankAccount(id, bankAccountId);
	}
	
	//fetch the Courses based on person id
	@GetMapping("/{id}")
	public List<Course> getCourses(@PathVariable  int id)
	{
		return personService.getCoursesBasedOnPersonId(id);
	}
	
	//enroll person in course
	@PutMapping("/{personId}/courses/{courseId}")
	public Person enrollPersonInCourses(@PathVariable  int personId,@PathVariable int courseId)
	{
		return personService.enrollPersonInCourses(personId, courseId);
	}
	
	//remove a person from the course
	@DeleteMapping("/{personId}/Courses/{courseId}")
	public Person removeAPersonFromCourse(@PathVariable int personId,@PathVariable int courseId)
	{
		return personService.removeAPersonFromCourse(personId, courseId);
	}
	
	@GetMapping("/fetch-test")
	public String testFetching()
	{
		return personService.testFetching();
	}
	
	@GetMapping("/fetch/pagination")
	public String testFetchings()
	{
		 return personService.testFetchings();
	}
	
	@GetMapping("/dynamic/fetch/pagination")
	public String dynamicTestFetching(@RequestParam int page,
										@RequestParam int size)
	{
		return personService.dynamicTestFetchings(page, size);
	}
	
	@GetMapping("/searchByName/{name}")
	public List<Person> findByPersonName(@PathVariable String name)
	{
		return personService.findByPersonName(name);
	}
	
	@GetMapping("/searchByAgeBetween/{minAge}/{maxAge}")
	public List<Person> findByPersonAge(@PathVariable int minAge,@PathVariable  int maxAge)
	{
		return personService.findPersonBasedOnAge(minAge, maxAge);
	}
	
	@GetMapping("/searchByNameIgnoreCase/{name}")
	public List<Person> findPersonByNameIgnoreCaes(@PathVariable String name)
	{
		return personService.findPersonByIgnoreCase(name);
	}
	
	@GetMapping("/searchByNameAndAge")
	public List<Person> findPersonByNameAndAge(@RequestParam String name,@RequestParam int age)
	{
		return personService.findPersonByNameAndAge(name, age);
	}
	
	@GetMapping("/countOfPersons/{name}")
	public String checkPeson(@PathVariable String name)
	{
		return personService.checkPerson(name);
	}
	
	@GetMapping("/getPersonByPassport/{passportNumber}")
	public Person getPersonByPassportNumber(@PathVariable String passportNumber)
	{
		return personService.getPersonByPassportNumber(passportNumber);
	}
	
	//get person by using the bankName
	@GetMapping("/getPersonByBankName/{bankName}")
	public Person getPersonByBankName(@PathVariable String bankName)
	{
		return personService.getPersonByBankName(bankName);
	}
	
	@GetMapping("/getPersonAboveAge/{age}")
	public List<Person> getPersonAboveAge(@PathVariable int age)
	{
		return personService.getPersonAboveAge(age);
	}
	
	@PatchMapping("/updateAge")
	public String updateAge(@RequestParam int age,@RequestParam int id)
	{
		return personService.updateAge(age, id);
	}
	
	@DeleteMapping("/deleteBankAccount/{name}")
	public String deleteBankAccount(@PathVariable String name)
	{
		return personService.deleteBankAccount(name);
	}
	
	@GetMapping("/getPersonsByBankName/{name}")
	public List<Person> getPersonsByBankName(@PathVariable  String name)
	{
		return personService.findPersonsByBankNames(name);
	}
	
	@GetMapping("/getPersonWithoutBankAccount")
	public List<Person> getPersonWithoutBankAccount()
	{
		return personService.findPersonsWithoutBankAccount();
	}
	
	@GetMapping("/getPersonWithouCourse")
	public List<Person> getPersonWithoutCourse()
	{
		return personService.findPersonsWithoutCourse();
	}
	
	@GetMapping("/projection")
	public List<PersonProjection> fetchPersonNameAndAge()
	{
		return personService.fetchPersonNameAndAge();
	}
	
	//find the required details using the class based projection
	@GetMapping("/personDTO")
	public List<PersonDTO> getPersonDetails()
	{
		return personService.findPersonDetails();
	}
	
	//dynamic projection
	@GetMapping("/dynamic/{age}")
	public List<PersonProjection> fetchPersonByAge(
	        @PathVariable Integer age)
	{
	    return personService.fetchPersonByAge(age);
	}
	
	
	//dynamic projection
	@GetMapping("/dynamic/names/{age}")
	public List<PersonNameProjection> fetchPersonNamesByAge(
	        @PathVariable Integer age)
	{
	    return personService.fetchPersonNamesByAge(age);
	}
	
	@PutMapping("/clearAutomatically/{id}/{age}")
	public void testClearAutomatically(@PathVariable  int id,@PathVariable int age)
	{
		personService.updateByAge(id, age);
	}
	
	
	@PutMapping("/flushAutomatically")
	public void flushAutomatically()
	{
		personService.testFlushAutomatically();
	}
	
	//test transaction
	@GetMapping("/testTransaction")
	public void testTransaction() throws IOException
	{
		personService.testTransaction();
	}
	
}
