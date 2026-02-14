package com.bank.ebanking_backend;

import com.bank.ebanking_backend.dtos.BankAccountDTO;
import com.bank.ebanking_backend.dtos.CurrentBankAccountDTO;
import com.bank.ebanking_backend.dtos.CustomerDTO;
import com.bank.ebanking_backend.dtos.SavingBankAccountDTO;
import com.bank.ebanking_backend.entities.*;
import com.bank.ebanking_backend.enums.AccountStatus;
import com.bank.ebanking_backend.enums.OperationType;
import com.bank.ebanking_backend.exceptions.BalanceNotSufficentException;
import com.bank.ebanking_backend.exceptions.BankAccountNotFoundException;
import com.bank.ebanking_backend.exceptions.CustomerNotFoundException;
import com.bank.ebanking_backend.mappers.BankAccountMapperImpl;
import com.bank.ebanking_backend.repositories.IAccountOperationRepository;
import com.bank.ebanking_backend.repositories.IBankAccountRepository;
import com.bank.ebanking_backend.repositories.ICustomerRepository;
import com.bank.ebanking_backend.services.BankAccountService;
import com.bank.ebanking_backend.services.IBankAccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

import static com.bank.ebanking_backend.enums.OperationType.CREDIT;

@SpringBootApplication
public class EbankingBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(EbankingBackendApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(IBankAccountService bankAccountService, BankAccountMapperImpl bankAccountMapper){
		return args -> {
			Stream.of("Jude","Belli","Rodry").forEach(name->{
				CustomerDTO customer = new CustomerDTO();
				customer.setName(name);
				customer.setEmail(name+"@gmail.com");
				bankAccountService.saveCustomer(customer);
			});

			bankAccountService.listCustomers().forEach(customer -> {
                try {
					bankAccountService.saveCurrentBankAccount(Math.random()*90000,9000, customer.getId());
					bankAccountService.saveSavingBankAccount(Math.random()*120000,5.5, customer.getId());

                } catch (CustomerNotFoundException e) {
                    e.printStackTrace();
                }
            });

			List<BankAccountDTO> bankAccounts = bankAccountService.bankAccountList();
			for (BankAccountDTO bankAccount: bankAccounts){
				for (int i=0; i<10; i++){
					String accountId;
					if(bankAccount instanceof SavingBankAccountDTO){
						accountId = ((SavingBankAccountDTO)bankAccount).getId();
					}else{
						accountId = ((CurrentBankAccountDTO)bankAccount).getId();
					}
					bankAccountService.credit(accountId,10000+Math.random()*120000,"Credit");
					bankAccountService.debit(accountId,10000+Math.random()*9000,"Debit");
				}
			}
		};
	}

	//@Bean
	CommandLineRunner start(ICustomerRepository customerRepository,
							IBankAccountRepository bankAccountRepository,
							IAccountOperationRepository accountOperationRepository){
		return  args -> {
			Stream.of("Fodjo", "Tchuente", "Joel").forEach(name -> {
				Customer customer = new Customer();
				customer.setName(name);
				customer.setEmail(name+"@gmail.com");
				customerRepository.save(customer);
			});
			customerRepository.findAll().forEach(cust->{
				CurrentAccount currentAccount = new CurrentAccount();
				currentAccount.setId(UUID.randomUUID().toString()); //obligé de definir le id manuellement cat il n'ya pas l'annotation @generatedValue dans l'enié pour gerer automaticement
				currentAccount.setBalance(Math.random()*90000);
				currentAccount.setCreatedAt(new Date());
				currentAccount.setStatus(AccountStatus.CREATED);
				currentAccount.setCustomer(cust);
				currentAccount.setOverDraft(9000);
				bankAccountRepository.save(currentAccount);

				SavingAccount savingAccount = new SavingAccount();
				savingAccount.setId(UUID.randomUUID().toString());
				savingAccount.setBalance(Math.random()*90000);
				savingAccount.setCreatedAt(new Date());
				savingAccount.setStatus(AccountStatus.CREATED);
				savingAccount.setCustomer(cust);
				savingAccount.setInterestRate(5.5);
				bankAccountRepository.save(savingAccount);
			});

			bankAccountRepository.findAll().forEach(acc->{
				for(int i=0;i<10;i++){
					AccountOperation accountOperation = new AccountOperation();
					accountOperation.setBankAccount(acc);
					accountOperation.setOperationDate(new Date());
					accountOperation.setOperationType(Math.random()>0.5? OperationType.DEBIT: CREDIT);
					accountOperation.setAmount(Math.random()*12000);

					accountOperationRepository.save(accountOperation);
				}

			});



		};
	}

	//@Bean
	CommandLineRunner commandLineRunner(BankAccountService bankAccountService){
		return args -> {
			bankAccountService.consulter();
		};
	}
}
