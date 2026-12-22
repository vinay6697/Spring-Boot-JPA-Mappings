package com.practice.JpaMappingDemo.mapping.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.JpaMappingDemo.mapping.entity.Course;
import com.practice.JpaMappingDemo.mapping.entity.Person;
import com.practice.JpaMappingDemo.mapping.respository.CourseRepository;

import jakarta.transaction.Transactional;

@Service
public class CourseService {

	@Autowired
	private CourseRepository courseRepository;
	
	@Transactional
	public List<Person> getPersonsByCourseId(int courseId)
	{
		Optional<Course> optionalCourse=courseRepository.findById(courseId);
		if(optionalCourse.isPresent())
		{
			List<Person> persons=optionalCourse.get().getPersons();
			return persons;
		}
		return null;
	}
}
