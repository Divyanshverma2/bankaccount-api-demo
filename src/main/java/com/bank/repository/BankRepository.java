package com.bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.bank.model.Bank;


public interface BankRepository extends JpaRepository<Bank ,Long> {

	@Query(value="select * from bank where id=?1",nativeQuery = true)
	public Bank BankById(Long id);

	@Modifying
	@Transactional
	@Query(value="update Bank set name=?2 where id=?1",nativeQuery = true)
	public int updateBankName(Long id, String name);
    
	
	@Modifying
	@Transactional
	@Query(value="update Bank set email=?2 where id=?1")
	public int updateBankEmail(Long id, String email); 
  
  @Query(value= "delete from Bank where id=?1",nativeQuery= true)
  public int deleteBank(Long id);

}
