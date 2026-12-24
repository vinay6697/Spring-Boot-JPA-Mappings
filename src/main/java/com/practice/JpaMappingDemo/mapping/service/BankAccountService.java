package com.practice.JpaMappingDemo.mapping.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.practice.JpaMappingDemo.mapping.entity.BankAccount;
import com.practice.JpaMappingDemo.mapping.entity.Person;
import com.practice.JpaMappingDemo.mapping.respository.BankAccountRepository;

@Service
public class BankAccountService {
	
	@Autowired
	private BankAccountRepository bankAccountRepository;
	
	public Person getPersonByBankAccount(int id)
	{
		Optional<BankAccount> optional=bankAccountRepository.findById(id);
		if(optional.isPresent())
		{
			System.out.println(optional.get().getPerson().getId());
			return optional.get().getPerson();
		}
		return null;
	}
	
	//add a bank account to an existing person
	public BankAccount saveBankAccountToExistingPerson(Person person,BankAccount bankAccount)
	{
		if(person!=null)
		{
			bankAccount.setPerson(person);
			return bankAccountRepository.save(bankAccount);
		}
		return null;
	}
	
	
	@Transactional
	public List<BankAccount> fetchAllBankAccounts(String name)
	{
		return bankAccountRepository.findBankAccountsByName(name);
	}

	
}
