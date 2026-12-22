package com.practice.JpaMappingDemo.mapping.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.JpaMappingDemo.mapping.entity.Person;
import com.practice.JpaMappingDemo.mapping.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {
	
	@Autowired
	private CourseService courseService;
	
	@GetMapping("/{courseId}")
	public List<Person> getPersonsById(@PathVariable int courseId)
	{
		return courseService.getPersonsByCourseId(courseId);
	}
}
