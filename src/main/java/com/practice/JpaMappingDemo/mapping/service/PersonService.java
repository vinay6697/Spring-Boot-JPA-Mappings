package com.practice.JpaMappingDemo.mapping.service;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import com.practice.JpaMappingDemo.mapping.dto.PersonDTO;
import com.practice.JpaMappingDemo.mapping.entity.BankAccount;
import com.practice.JpaMappingDemo.mapping.entity.Course;
import com.practice.JpaMappingDemo.mapping.entity.Passport;
import com.practice.JpaMappingDemo.mapping.entity.Person;
import com.practice.JpaMappingDemo.mapping.projection.PersonNameProjection;
import com.practice.JpaMappingDemo.mapping.projection.PersonProjection;
import com.practice.JpaMappingDemo.mapping.respository.CourseRepository;
import com.practice.JpaMappingDemo.mapping.respository.PassportRepository;
import com.practice.JpaMappingDemo.mapping.respository.PersonRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class PersonService {

	private PersonRepository personRepository;
	private PassportRepository passportRepository;
	
	@Autowired
	private CourseRepository courseRepository;
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public PersonService(
			PersonRepository personRepository,
			PassportRepository passportRepository) 
	{
		this.personRepository = personRepository;
		this.passportRepository = passportRepository;
	}
	
	@Transactional(readOnly = true)
	public Person savePerson(Person person)
	{
		Passport passport=person.getPassport();
		List<BankAccount> bankAccounts=person.getBankAccounts();
		if(passport!=null)
		{
			passport.setPerson(person);
		}
		
		if(bankAccounts!=null)
		{
			for(BankAccount accounts:bankAccounts)
			{
				accounts.setPerson(person);
			}
		}
		
		//for courses
		List<Course> courses=person.getCourses();
		
		if(courses!=null)
		{
			for(Course course:courses)
			{
				course.getPersons().add(person);
			}
		}
		return personRepository.save(person);
	}
	
	@Transactional
	public Person updatePerson(Person person)
	{
		return personRepository.save(person);
	}
	
	@Transactional
	public String deletePerson(int id)
	{
		Optional<Person> person=personRepository.findById(id);
		if(person.isPresent())
		{
			Person savedPerson=person.get();
			personRepository.delete(savedPerson);
			return "person object deleted successfully";
		}
		else
			return "id "+id+" not found";
	}
	
	@Transactional
	public void refreshPerson(Integer id)
	{
		Person person=entityManager.find(Person.class, id);
		Passport passport=person.getPassport();
		
		person.setAge(35);
		passport.setPassportNumber("p999999");
		
		System.out.println("Before refresh");
		System.out.println(person.getAge());
		System.out.println(passport.getPassportNumber());
		
		entityManager.refresh(person);
		
		System.out.println("After refresh");
		System.out.println(person.getAge());
		System.out.println(passport.getPassportNumber());
		
		entityManager.clear();
	}
	
	@Transactional
	public Person getPerson(Integer id)
	{
		Optional<Person> optional=personRepository.findById(id);
		if(optional.isPresent())
		{
			
			Person person=optional.get();
			return person;
		}
		else
			return null;
	}
	
	//find passport using passport id
	@Transactional()
	public Passport findPasssport(Integer id)
	{
		Optional<Passport> passport=passportRepository.findById(id);
		if(passport.isPresent())
		{
			return passport.get();
		}
		return null;
	}
	
	
	//find passport by person id
	@Transactional
	public Passport findPassportByPersonId(Integer id)
	{
		Optional<Person> person=personRepository.findById(id);
		if(person.isPresent())
		{
			return person.get().getPassport();
		}
		return null;
	}
	
	@Transactional //find person by passport id
	public Person findPersonByPassportId(Integer id)
	{
		Optional<Passport> passport=passportRepository.findById(id);
		if(passport.isPresent())
		{
			return passport.get().getPerson();
		}
		return null;
	}
	
	public List<BankAccount> getAllAccounts(int id)
	{
		Optional<Person> optional =personRepository.findById(id);
		if(optional.isPresent())
		{
			System.out.println("hello");
			return optional.get().getBankAccounts();
		}
		return null;
	}
	
	@Transactional
	public Person getAndUpdateAccount(int id,Person person)
	{
		Optional<Person> optional=personRepository.findById(id);
		if(optional.isPresent())
		{
			Person savedperson=optional.get();
			savedperson.setName(person.getName());
			
			List<BankAccount> bankAccounts=savedperson.getBankAccounts();
			for(BankAccount bankAccount:bankAccounts)
			{
				if(bankAccount.getId()==person.getBankAccounts().get(0).getId())
				{
					bankAccount.setBankName(person.getBankAccounts().get(0).getBankName());
					break;
				}
			}
			return savedperson;
			
		}
		else {
			return null;
		}
	}
	
	@Transactional
	public Person removeBankAccount(int personId,int accountId)
	{
		Optional<Person> opt=personRepository.findById(personId);
		if(opt.isPresent())
		{
			Person person=opt.get();
			List<BankAccount> savedBankAccounts=person.getBankAccounts();
			Iterator<BankAccount> iterator=savedBankAccounts.iterator();
			while(iterator.hasNext())
			{
				System.out.println("then go ");
				BankAccount bankAccount=iterator.next();
				if(bankAccount.getId()==accountId)
				{
					bankAccount.setPerson(null);
					iterator.remove();
					break;
				}
			}
			return person;
		}
		return null;
	}
	
	//get all the courses based on personId
	public List<Course> getCoursesBasedOnPersonId(int id)
	{
		Optional<Person> option=personRepository.findById(id);
		if(option.isPresent())
		{
			List<Course> courses=option.get().getCourses();
			return courses;
		}
		else {
			return null;
		}
	}
	
	//enroll the person in the course
	@Transactional
	public Person enrollPersonInCourses(int personId,int courseId)
	{
		Optional<Person> optionalPerson=personRepository.findById(personId);
		Optional<Course> optionalCourse=courseRepository.findById(courseId);
		
		if(optionalPerson.isPresent() && optionalCourse.isPresent())
		{
			Person person=optionalPerson.get();
			Course course=optionalCourse.get();
			
			boolean alreadyEnrolled=false;
			List<Course> courses=person.getCourses();
			if(courses!=null)
			{
				for(Course cour:courses)
				{
					if(cour.getId()==courseId)
					{
						alreadyEnrolled=true;
						break;
					}
				}
			}
			
			if(alreadyEnrolled==false)
			{
				person.getCourses().add(course);
				course.getPersons().add(person);
			}
			return person;
		}
		else {
			return null;
		}
	}

	//remove a person from the existing course
	@Transactional
	public Person removeAPersonFromCourse(int personId,int courseId)
	{
		Optional<Person> optionalPerson=personRepository.findById(personId);
		Optional<Course> optionalCourse=courseRepository.findById(courseId);
		
		if(optionalPerson.isPresent() && optionalCourse.isPresent())
		{
			Person person=optionalPerson.get();
			Course course=optionalCourse.get();
			
			person.getCourses().remove(course);
			course.getPersons().remove(person);

			return person;
		}
		return null;
	}
	
	@Transactional(readOnly=true)
	public  String testFetching()
	{
//		List<Person> persons = personRepository.findAllWithCourses();
		List<Person> persons = personRepository.findAll();

	    for(Person person : persons)
	    {
	        System.out.println(person.getName());

	        System.out.println(person.getCourses().size());
	        System.out.println("-----------------------------------------");
	    }

	    return "Fetching completed";
	}
	
	
	@Transactional(readOnly = true)
	public String testFetchings()
	{
		/*
		 * this is good if we want to sort by only one field 
		 */
//		Sort sort=Sort.by("age").ascending();
		
		/*
		 * if we want to sort multiple fields together then we should 
		 * use order parameter
		 */
		Sort sort=Sort.by(Sort.Order.desc("age"),Sort.Order.asc("id"));
		Pageable pageable=PageRequest.of(0, 3,sort);
		Slice<Person> persons=personRepository.findAllBy(pageable);
		
		for(Person person:persons)
		{
			System.out.println(person.getName()+" "+person.getAge());
		}
		return "fetching completed";
	}
	
	/*
	 * Dynamic pagination
	 */
		@Transactional
		public String dynamicTestFetchings(int page,int size)
		{
			Sort sort=Sort.by(Sort.Order.desc("age"),Sort.Order.asc("id"));
			Pageable pageable=PageRequest.of(page, size,sort);
			Slice<Person> persons=personRepository.findAllBy(pageable);
			for(Person person:persons)
			{
				System.out.println(person.getName()+"\t"+person.getAge());
			}
			return "data fetched successfully";
		}
		
		
		// to fetch persons based on the name provided
		@Transactional(readOnly = true)
		public List<Person> findByPersonName(String name)
		{
			return personRepository.findByName(name);
		}
		
		//to fetch persons based on the given age
		@Transactional
		public List<Person> findPersonBasedOnAge(int minAge,int maxAge)
		{
			return personRepository.findByAgeBetween(minAge, maxAge);
		}
		
		
		//find the person by name ignoring the cases
		@Transactional
		public List<Person> findPersonByIgnoreCase(String name)
		{
			return personRepository.findPersonByNameIgnoreCase(name);
		}
		
		@Transactional
		public List<Person> findPersonByNameAndAge(String name,int age)
		{
			return personRepository.findPersonByNameAndAge(name, age);
		}
		
		@Transactional
		public String checkPerson(String name)
		{
			if(personRepository.existsByNameIgnoreCase(name))
			{
				long count=personRepository.countByNameIgnoreCase(name);
				
				return "count of person with "+name+"is:"+count;
			}
			
			return "no person found with "+name;
		}
		
		//find person by passportNumber
		@Transactional
		public Person getPersonByPassportNumber(String passportNumber)
		{
			return personRepository.findByPassport_PassportNumber(passportNumber);
		}
		
		//find person by bankName
		@Transactional
		public Person getPersonByBankName(String bankName)
		{
			return personRepository.findDistinctByBankAccounts_BankNameIgnoreCase(bankName);
		}
		
		@Transactional
		public List<Person> getPersonAboveAge(int age)
		{
			return personRepository.findPersonAboveAge(age);
		}
		
		//to update the age using the query and @modifying annotation
		@Transactional
		public String updateAge(int age,int id)
		{
			int row=personRepository.updateAge(age, id);
			if(row>0)
				return "Age updated successfully";
			else {
				return "age not updated";
			}
		}
		
		
		//to delete the bankAccount
		@Transactional
		public String deleteBankAccount(String name)
		{
			int row=personRepository.deleteByBankAccount(name);
			if(row>0)
				return "Bank Account with name "+name+" deleted successfully";
			else {
				return name+" bank not deleted";
			}
		}
		
		
		//get persons by bankName
		@Transactional
		public List<Person> findPersonsByBankNames(String name)
		{
			return personRepository.findPersonsByBankName(name);
		}
		
		//get persons who does not have bankAccount
		@Transactional
		public List<Person> findPersonsWithoutBankAccount()
		{
			return personRepository.findPersonWithoutBankAccount();
		}
		
		@Transactional
		public List<Person> findPersonsWithoutCourse()
		{
			return personRepository.findPeronWithoutCourse();
		}
		
		@Transactional
		public List<PersonProjection> fetchPersonNameAndAge()
		{
			return personRepository.fetchPersonNameAndAge();
		}
		
		//to fetch the required details using Class based projection
		@Transactional
		public List<PersonDTO> findPersonDetails()
		{
			return personRepository.findPersonDetails();
		}
		
		
		//dynamic projection
		@Transactional
		public List<PersonProjection> fetchPersonByAge(Integer age)
		{
		    return personRepository.findByAge(
		            age, PersonProjection.class);
		}
		
		//dynamic projection
		@Transactional
		public List<PersonNameProjection> fetchPersonNamesByAge(Integer age)
		{
		    return personRepository.findByAge(
		            age, PersonNameProjection.class);
		}
		
		
		//clear automatically is true
		@Transactional
		public void updateByAge(int id,int age)
		{
			Person person1=personRepository.findById(id).get();
			System.out.println(person1.getAge());
			
			personRepository.updateByAge(id, age);
			
			Person person2=personRepository.findById(id).get();
			System.out.println(person2.getAge());
		}
		
		//flush automatically is true
		@Transactional
		public void testFlushAutomatically()
		{
			Course course=courseRepository.findById(1).orElseThrow();
			System.out.println("Before: "+course.getDuration());
			
			course.setDuration(90);
			
			personRepository.updateByAge(1, 40);
		}
		
		//test transaction management
		@Transactional(readOnly = true)
		public void testTransaction() 
		{
			Person person = personRepository.findById(1).orElseThrow();

		    System.out.println("Before: " + person.getAge());

		    person.setAge(65);

		    System.out.println("After: " + person.getAge());
		}
}
















