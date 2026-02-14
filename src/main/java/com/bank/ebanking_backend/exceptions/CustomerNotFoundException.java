package com.bank.ebanking_backend.exceptions;

import com.bank.ebanking_backend.entities.Customer;

/**
 * CustomerNotFoundException.java
 * <p>
 * Auteur: Administrateur
 */
public class CustomerNotFoundException extends Exception{
    public CustomerNotFoundException(String message){
        super(message);
    }
}
