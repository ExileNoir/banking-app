package com.infernalwhaler.bankingapp.service.Impl;

import com.infernalwhaler.bankingapp.dto.AccountDto;
import com.infernalwhaler.bankingapp.mapper.Mapper;
import com.infernalwhaler.bankingapp.model.Account;
import com.infernalwhaler.bankingapp.repository.AccountRepository;
import com.infernalwhaler.bankingapp.service.AccountService;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * @author Sdeseure
 * @project banking-app
 * @date 2/09/2025
 */

@Service
public class AccountServiceImpl implements AccountService {

    private static final String ACCOUNT_WITH_ID_D_NOT_FOUND = "Account with id %d not found";
    private static final String ACCOUNT_HOLDER_NAME = "accountHolderName";
    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(final AccountDto accountDto) {
        final Account accountSaved = accountRepository.save(Mapper.mapToAccount(accountDto));
        return Mapper.mapToAccountDto(accountSaved);
    }

    @Override
    public AccountDto findAccountById(final Long id) {
        final Account account = accountRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format(ACCOUNT_WITH_ID_D_NOT_FOUND, id)));

        return Mapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto deposit(final Long id, final Double amount) {
        final Account account = accountRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format(ACCOUNT_WITH_ID_D_NOT_FOUND, id)));

        account.setBalance(account.getBalance() + amount);
        return Mapper.mapToAccountDto(accountRepository.save(account));
    }

    @Override
    public AccountDto withdraw(final Long id, final Double amount) {
        final Account account = accountRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format(ACCOUNT_WITH_ID_D_NOT_FOUND, id)));

        account.setBalance(account.getBalance() - amount);
        return Mapper.mapToAccountDto(accountRepository.save(account));
    }

    @Override
    public List<AccountDto> findAllAccounts() {
        final List<Account> accounts = accountRepository.findAll(Sort.by(Sort.Direction.ASC, ACCOUNT_HOLDER_NAME));

        return accounts.stream().map(Mapper::mapToAccountDto).toList();
    }

    @Override
    public void deleteAccountById(Long id) {
        final Account account = accountRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format(ACCOUNT_WITH_ID_D_NOT_FOUND, id)));

        accountRepository.delete(account);
    }
}
