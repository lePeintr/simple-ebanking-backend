package com.bank.ebanking_backend.exceptions;

/**
 * BankAccountNotFoundException.java
 * <p>
 * Auteur: Administrateur
 */
public class BankAccountNotFoundException extends Exception {
    public BankAccountNotFoundException(String message) {
        super(message);
    }
}
