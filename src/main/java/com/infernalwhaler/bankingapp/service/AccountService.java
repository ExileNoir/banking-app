package com.infernalwhaler.bankingapp.service;

import com.infernalwhaler.bankingapp.dto.AccountDto;

import java.util.List;

/**
 * @author Sdeseure
 * @project banking-app
 * @date 2/09/2025
 */

public interface AccountService {

    AccountDto createAccount(AccountDto account);

    AccountDto findAccountById(Long id);

    AccountDto deposit(Long id, Double amount);

    AccountDto withdraw(Long id, Double amount);

    List<AccountDto> findAllAccounts();

    void deleteAccountById(Long id);

}
