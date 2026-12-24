package com.practice.JpaMappingDemo.mapping.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.JpaMappingDemo.mapping.entity.BankAccount;
import com.practice.JpaMappingDemo.mapping.entity.Person;
import com.practice.JpaMappingDemo.mapping.service.BankAccountService;

@RestController
@RequestMapping("/bankAccount")
public class BankController {
	
	@Autowired
	private BankAccountService bankAccountService;
	
	@GetMapping("/{id}/bankAccount")
	public Person getBankAccount(@PathVariable  int id,@RequestBody BankAccount bankAccount)
	{
		System.out.println(id);
		return bankAccountService.getPersonByBankAccount(id);
	}
	
	@GetMapping("/getAllAccountsByName/{name}")
	public List<BankAccount> getBankAccountsByName(@PathVariable String name)
	{
		return bankAccountService.fetchAllBankAccounts(name);
	}

}
