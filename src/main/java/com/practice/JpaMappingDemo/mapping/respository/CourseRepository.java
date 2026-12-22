package com.practice.JpaMappingDemo.mapping.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.practice.JpaMappingDemo.mapping.entity.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer>{

}
