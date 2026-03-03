package com.youTube.Banking_app.DTO;

import lombok.Data;

@Data
public class AccountDTO
{
	private Long id;
	private String accountHolderName;
	private Double balance;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public Double getBalance() {
		return balance;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}
	public AccountDTO(Object object,String accountHolderName, Double balance) {
		super();
		this.id = (Long) object;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}
	public AccountDTO() {
		super();
	}

}
