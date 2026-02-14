package com.bank.ebanking_backend.repositories;

import com.bank.ebanking_backend.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IBankAccountRepository extends JpaRepository<BankAccount,String> {

}
