package com.bank.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.model.Bank;
import com.bank.repository.BankRepository;

@Service
public class BankService {
	@Autowired
	public BankRepository bankRepository;

	public Bank saveData(Bank bnk) {

		return bankRepository.save(bnk);
	}

	public Optional<Bank> getDataById(Long id) {
		System.out.println("======BankService==========");
		System.out.println("=====id======"+id);
	return bankRepository.findById(id);
	
	}

	public List<Bank> getDataAll() {
	return bankRepository.findAll();
	}

	public Bank getBankWithId(Long id) {
		
		return bankRepository.BankById(id);
	}

	public int updateBankName(Long id, String name) {
		return bankRepository.updateBankName(id,name);
	}

	public int updateBankEmail(Long id, String email) {
		
	
		return bankRepository.updateBankEmail(id, email);
	
	}

	public String deleteData(Long id) {
		
		 bankRepository.deleteById(id);
return "bank delete successfully";	
	}
	

	

	

	
	

	

}
