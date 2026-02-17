package com.rahul.banking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rahul.banking.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
