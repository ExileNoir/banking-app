package com.infernalwhaler.bankingapp.repository;

import com.infernalwhaler.bankingapp.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Sdeseure
 * @project banking-app
 * @date 2/09/2025
 */

public interface AccountRepository extends JpaRepository<Account, Long> {
}
