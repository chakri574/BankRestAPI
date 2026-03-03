package com.youTube.Banking_app.Service;

import java.time.temporal.TemporalAmount;
import java.util.List;
import java.util.stream.Collectors;

import javax.security.auth.login.AccountNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.youTube.Banking_app.DTO.AccountDTO;
import com.youTube.Banking_app.Entity.Account;
import com.youTube.Banking_app.Mapper.AccountMapper;
import com.youTube.Banking_app.Repository.AccountRepository;


@Service
public class AccountServiceImp implements AccountService
{ 
	@Autowired
	private AccountRepository accountRepository;

	@Override
	public AccountDTO createAccount(AccountDTO accountDTO)
	{
		Account account = AccountMapper.mapToAccount(accountDTO);
		Account saveaccount = accountRepository.save(account);
		return AccountMapper.mapToAccountDTO(saveaccount);
	}

	@Override
	public AccountDTO getAccountById(Long id)
	{
		Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException(" account doesn't exits"));
		return AccountMapper.mapToAccountDTO(account);
	}

	@Override
	public AccountDTO deposit(Long id, double amount)
	{
		Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException(" account doesn't exits"));
		
//		old amount + add amount
		double totalamount =account.getBalance() + amount;
//		total amount save and update
		account.setBalance(totalamount);
		Account amountupdate = accountRepository.save(account);
		return AccountMapper.mapToAccountDTO(amountupdate);
	}

	@Override
	public AccountDTO withdraw(Long id, double amount)
	{
		Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException(" account doesn't exits"));
		
		if(account.getBalance() < amount)
		{	
			throw new RuntimeException("amount is insufficient amount");
		}
		double totalamount =account.getBalance() - amount;
		account.setBalance(totalamount);
		Account withdrawamount = accountRepository.save(account);
		return AccountMapper.mapToAccountDTO(withdrawamount);
	}

	@Override
	public List<AccountDTO> getAllAcount()
	{
	    List<Account> accounts = accountRepository.findAll();
	    return accounts.stream()
	            .map(AccountMapper::mapToAccountDTO)
	            .collect(Collectors.toList());
	}

	@Override
	public void deleteAccount(Long id)
	{
	    if (!accountRepository.existsById(id)) {
	        throw new RuntimeException("Account with id " + id + " does not exist");
	    }
	    
	    accountRepository.deleteById(id);
	}
}
