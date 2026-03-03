package com.youTube.Banking_app.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.youTube.Banking_app.DTO.AccountDTO;
import com.youTube.Banking_app.Service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController
{
	@Autowired
  private AccountService accountService;
  
  // add account
	@PostMapping
	public ResponseEntity<AccountDTO> addAccount(@RequestBody AccountDTO accountDTO)
	{
		return new ResponseEntity<AccountDTO>(accountService.createAccount(accountDTO),HttpStatus.CREATED);
	}
	
  // get by id
	@GetMapping("/{id}")
	public ResponseEntity<AccountDTO> getAccountById(@PathVariable Long id)
	{
		return new ResponseEntity<AccountDTO>(accountService.getAccountById(id),HttpStatus.OK);
	}
	
//	deposit amount
	@PutMapping("/{id}/deposit")
	public ResponseEntity<AccountDTO>  deposit(@PathVariable Long id,@RequestBody Map<String, Double> request)
	{
		Double amount = request.get("amount");
		return new ResponseEntity<AccountDTO>(accountService.deposit(id,amount),HttpStatus.OK);
	}
	
//	withdraw amount
	@PutMapping("/{id}/withdraw")
	public ResponseEntity<AccountDTO> withdraw(@PathVariable Long id,@RequestBody Map<String, Double> request)
	{
		Double amount = request.get("amount");
		return new ResponseEntity<AccountDTO>(accountService.withdraw(id,amount),HttpStatus.OK);
	}
	
//	get all accounts
	@GetMapping
	public  ResponseEntity<List<AccountDTO>> getAllAcount()
	{
		return new ResponseEntity<List<AccountDTO>>(accountService.getAllAcount(),HttpStatus.OK);
	}
	
//	delete account
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAccount(@PathVariable Long id)
	{
	   accountService.deleteAccount(id);
	   return  ResponseEntity.ok("account delete successfully");
		
	}
}
