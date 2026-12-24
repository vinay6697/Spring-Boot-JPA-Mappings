package com.practice.JpaMappingDemo.mapping.respository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.practice.JpaMappingDemo.mapping.entity.Passport;

public interface PassportRepository extends JpaRepository<Passport, Integer>{

}
