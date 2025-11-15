package com.kirmorozov1992.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kirmorozov1992.entity.Account;
import com.kirmorozov1992.exception.AccountNotFoundException;
import com.kirmorozov1992.repository.AccountRepository;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Long createAccount(String name, String email, Integer bill) {
        
        Account account = new Account(name, email, bill);
        return accountRepository.save(account).getId();

    }

    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
        .orElseThrow(() -> new AccountNotFoundException("Can`t find account with id " + id));
    }

}
