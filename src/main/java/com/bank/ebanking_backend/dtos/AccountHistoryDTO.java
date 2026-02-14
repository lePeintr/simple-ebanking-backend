package com.bank.ebanking_backend.dtos;

import java.util.List;

/**
 * AccountHistotyDTO.java
 * <p>
 * Auteur: Administrateur
 */
public class AccountHistoryDTO {
    private String accountId;
    private double balance;
    private int totalPages;
    private int pageSize;
    private int currentPage;
    private List<AccountOperationDTO> accountOperationDTOS;

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public List<AccountOperationDTO> getAccountOperationDTOS() {
        return accountOperationDTOS;
    }

    public void setAccountOperationDTOS(List<AccountOperationDTO> accountOperationDTOS) {
        this.accountOperationDTOS = accountOperationDTOS;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }
}
