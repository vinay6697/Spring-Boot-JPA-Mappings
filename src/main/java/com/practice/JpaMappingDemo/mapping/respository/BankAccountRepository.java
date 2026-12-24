package com.practice.JpaMappingDemo.mapping.respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.practice.JpaMappingDemo.mapping.entity.BankAccount;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccount, Integer>{
	
	@Query(value = "SELECT * FROM bank_Account WHERE bank_name=:bankName",nativeQuery = true)
	List<BankAccount> findBankAccountsByName(@Param("bankName") String bankName);

}
