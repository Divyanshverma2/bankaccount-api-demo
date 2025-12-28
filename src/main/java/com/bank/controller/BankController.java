package com.bank.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.model.Bank;
import com.bank.service.BankService;

@RestController
public class BankController {

	@Autowired
	public BankService bankService;

	@PostMapping("/bank")
	public Bank saveData(@RequestBody Bank bnk) {
		System.err.println("=====save========");
		return bankService.saveData(bnk);

	}

	/**
	 * 
	 * @param id
	 * @return
	 */
	@GetMapping("/home/getById")
	public Bank getBank(@RequestParam("id") Long id) {
		Optional<Bank> result = bankService.getDataById(id);
		Bank bnk = null;
		if (result.isPresent()) {
			bnk = result.get();
			System.err.println("=======id=======");
		}
		return bnk;
	}

	/**
	 * 
	 * @return
	 */
	@GetMapping("/bank/all")
	public List<Bank> getDataAll() {
		List<Bank> result = bankService.getDataAll();
		return result;
	}

	/**
	 * 
	 * @param id
	 * @return
	 */
	@GetMapping("/bank/id/{id}")
	public Bank getDataAll(@PathVariable("id") Long id) {
		Bank result = bankService.getBankWithId(id);
		return result;
	}

	/**
	 * 
	 * @param bnk
	 * @return
	 */

	@PutMapping("/update")
	public String updateName(@RequestBody Bank bnk) {
		String result = null;
		Long id = bnk.getId();
		String name = bnk.getName();
		int count = bankService.updateBankName(id, name);
		if (count > 0) {
			result = "  name update successfully";
		} else {
			result = "name not update successfully";
		}
		return result;
	}

	/**
	 * 
	 * @param bnk
	 * @return
	 */
	@PutMapping("/email")
	public String updateEmail(@RequestBody Bank bnk) {
		
		System.err.println("========BankController==========");
		String result = "";
		Long id = bnk.getId();
		System.err.println("=======id====="+id);
		String email = bnk.getEmail();
		System.err.println("=======email======"+email);
		int bn = bankService.updateBankEmail(id, email);
		if (bn > 0) {
			result = "email update successfully";
		} else {
			result = "email not update successfully";
		}
		return result;
	}

	/**

	 * @param id
	 * @return
	 */
	@DeleteMapping("/delete/{id}")
	public String Delete(@PathVariable("id") Long id) {
		return bankService.deleteData(id);

	}
}
