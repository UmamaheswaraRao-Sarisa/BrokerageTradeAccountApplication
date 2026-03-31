package com.brokerage_account_service.account.service;

import com.brokerage_account_service.account.model.Account;
import com.brokerage_account_service.account.model.Stock;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AccountService {

    private Map<Long, Account> accountMap = new HashMap<>();

    public Account createAccount(Account account){
        accountMap.put(account.getAccountId(), account);
        return account;
    }

    public Account getAccount(Long id){
        return accountMap.get(id);
    }

    public Account addStock(Long accountId, Stock stock){
        Account account = accountMap.get(accountId);

        if(account==null){
            throw new RuntimeException("Account not found");
        }

        if(account.getPortfolio()==null){
            account.setPortfolio(new ArrayList<>());
        }

        double cost = stock.getPrice()*stock.getQuantity();

        if(account.getBalance()<cost){
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance()-cost);
        account.getPortfolio().add(stock);

        return account;
    }

    public Account addMoney(Long accountId, double amount){
        Account account = accountMap.get(accountId);

        if(account == null){
            throw new RuntimeException("Account not found");
        }

        account.setBalance(account.getBalance()+ amount);

        return account;
    }

    public List<Stock> getPortfolio(Long accountId){
        Account account = accountMap.get(accountId);

        if(account == null){
            throw new RuntimeException("Account not found");
        }

        return account.getPortfolio();
    }

    public double totalPortfolioValue(Long accountId){
        Account account = accountMap.get(accountId);

        if(account == null){
            throw new RuntimeException("Account not found");
        }

        return account.getPortfolio().stream()
                .mapToDouble(stock->stock.getPrice()*stock.getQuantity()).sum();

    }

}
