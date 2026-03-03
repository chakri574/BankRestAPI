package com.youTube.Banking_app.Service;

import java.util.List;

import com.youTube.Banking_app.DTO.AccountDTO;

public interface AccountService
{
  AccountDTO createAccount(AccountDTO accountDto);
  
  AccountDTO getAccountById(Long id);
  
  AccountDTO deposit(Long id, double amount);
  
  AccountDTO withdraw(Long id, double amount);
  
  List<AccountDTO> getAllAcount();
  
  void deleteAccount(Long id);
}
