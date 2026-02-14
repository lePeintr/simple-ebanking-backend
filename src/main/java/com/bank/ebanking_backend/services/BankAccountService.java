package com.bank.ebanking_backend.services;

import com.bank.ebanking_backend.entities.BankAccount;
import com.bank.ebanking_backend.entities.CurrentAccount;
import com.bank.ebanking_backend.entities.SavingAccount;
import com.bank.ebanking_backend.repositories.IBankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * BankAccountService.java
 * <p>
 * Auteur: Administrateur
 */
@Service
@Transactional
public class BankAccountService{
    @Autowired
    IBankAccountRepository bankAccountRepository;

    public void consulter(){
        BankAccount bankAccount = bankAccountRepository.findById("11f5c5b1-fd68-430a-b3d6-1e7f4da34e9f").orElse(null);
        if(bankAccount!=null){
            System.out.println("***********bank account*********");
            System.out.println(bankAccount.getId());
            System.out.println(bankAccount.getStatus());
            System.out.println(bankAccount.getCreatedAt());
            System.out.println(bankAccount.getCustomer().getName());
            System.out.println(bankAccount.getBalance());
            System.out.println(bankAccount.getClass().getSimpleName());
            if(bankAccount instanceof CurrentAccount){
                System.out.println("Over Draft=>"+((CurrentAccount) bankAccount).getOverDraft());
            }else if(bankAccount instanceof SavingAccount){
                System.out.println("Rate=>"+((SavingAccount) bankAccount).getInterestRate());
            }

            bankAccount.getAccountOperations().forEach(op->{
                System.out.println(op.getOperationType()+"\t"+op.getOperationDate()+"\t"+op.getAmount());
            });
        }
    }


}
