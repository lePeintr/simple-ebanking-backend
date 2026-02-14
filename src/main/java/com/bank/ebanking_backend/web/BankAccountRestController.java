package com.bank.ebanking_backend.web;

import com.bank.ebanking_backend.dtos.AccountHistoryDTO;
import com.bank.ebanking_backend.dtos.AccountOperationDTO;
import com.bank.ebanking_backend.dtos.BankAccountDTO;
import com.bank.ebanking_backend.exceptions.BankAccountNotFoundException;
import com.bank.ebanking_backend.services.IBankAccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * BankAccountRestController.java
 * <p>
 * Auteur: Administrateur
 */
@RestController
@CrossOrigin("*")
public class BankAccountRestController {

    IBankAccountService bankAccountService;

    public BankAccountRestController(IBankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @GetMapping("/accounts/{accountId}")
    public BankAccountDTO getBankAccount(@PathVariable String accountId) throws BankAccountNotFoundException {
        return bankAccountService.getBankAccount(accountId);
    }

    @GetMapping("/accounts")
    public List<BankAccountDTO> listAccounts(){
    return bankAccountService.bankAccountList();
    }

    @GetMapping("/accounts/{accountId}/operations")
    public List<AccountOperationDTO> getHistory(@PathVariable String accountId){
        return bankAccountService.accountHistory(accountId);
    }

    @GetMapping("/accounts/{accountId}/pageOperations")
    public AccountHistoryDTO getAccountHistory(@PathVariable String accountId,
                                                     @RequestParam(name="page",defaultValue = "0") int page,
                                                     @RequestParam(name="size",defaultValue = "5") int size) throws BankAccountNotFoundException {
        return bankAccountService.getAccountHistory(accountId,page,size);
    }
}
