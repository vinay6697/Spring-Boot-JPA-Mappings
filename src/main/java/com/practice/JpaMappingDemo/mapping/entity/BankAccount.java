package com.practice.JpaMappingDemo.mapping.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;

@Entity
public class BankAccount {
	
	@Id
	@GeneratedValue(strategy= GenerationType.SEQUENCE,generator = "bank_Account_Gen")
	@SequenceGenerator(name = "bank_Account_Gen",
	sequenceName = "bank_Account_seq",
	initialValue = 100,
	allocationSize = 1
	)
	private int id;
	private String accountNumber;
	private String bankName;
	
	@ManyToOne
	@JoinColumn(name="person_id")
	@JsonBackReference("person-bankaccounts")
	private Person person;
	
	//Getters and Setters
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public Person getPerson() {
		return person;
	}
	public void setPerson(Person person) {
		this.person = person;
	}
}
