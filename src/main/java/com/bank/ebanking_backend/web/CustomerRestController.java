package com.bank.ebanking_backend.web;

import com.bank.ebanking_backend.dtos.CustomerDTO;
import com.bank.ebanking_backend.entities.Customer;
import com.bank.ebanking_backend.exceptions.CustomerNotFoundException;
import com.bank.ebanking_backend.services.BankAccountServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CustomerRestController.java
 * <p>
 * Auteur: Administrateur
 */
@RestController
//@RequestMapping("/customers")
//@Slf4j
//@AllArgsConstructor
@CrossOrigin("*")
public class CustomerRestController {
    private BankAccountServiceImpl bankAccountService;

    public CustomerRestController(BankAccountServiceImpl bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @GetMapping("/customers")
    public List<CustomerDTO> customers(){
        return bankAccountService.listCustomers();
    }

    @GetMapping("/customers/search")
    public List<CustomerDTO> searchCustomers(@RequestParam(name="keyword",defaultValue = "") String keyword){
        return bankAccountService.searchCustomers(keyword);
    }

    @GetMapping("/customers/{id}")
    public CustomerDTO getCustomer(@PathVariable(name = "id") Long customerId) throws CustomerNotFoundException {
        return bankAccountService.getCustomer(customerId);
    }

    @PostMapping("/customers")
    public CustomerDTO saveCustomer(@RequestBody CustomerDTO customerDTO){
        return bankAccountService.saveCustomer(customerDTO);
    }

    @PutMapping("/customers/{customerId}")
    public CustomerDTO updateCustomer(@PathVariable Long customerId, @RequestBody CustomerDTO customerDTO){
        customerDTO.setId(customerId);
        return bankAccountService.updateCustomer(customerDTO);
    }

    @DeleteMapping("/customers/{id}")
    public void deleteCustomer(@PathVariable  Long id){
        bankAccountService.deleteCustomer(id);

    }
}
