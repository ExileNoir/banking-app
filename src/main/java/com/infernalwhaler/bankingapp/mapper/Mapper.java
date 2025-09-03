package com.infernalwhaler.bankingapp.mapper;

import com.infernalwhaler.bankingapp.dto.AccountDto;
import com.infernalwhaler.bankingapp.model.Account;

/**
 * @author Sdeseure
 * @project banking-app
 * @date 2/09/2025
 */

public class Mapper {


    public static Account mapToAccount(AccountDto accountDto) {
        return new Account(accountDto.id(), accountDto.accountHolderName(), accountDto.balance());
    }

    public static AccountDto mapToAccountDto(Account account) {
        return new AccountDto(account.getId(), account.getAccountHolderName(), account.getBalance());
    }
}
