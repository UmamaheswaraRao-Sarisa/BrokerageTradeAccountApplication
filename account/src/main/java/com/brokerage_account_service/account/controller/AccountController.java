package com.brokerage_account_service.account.controller;

import com.brokerage_account_service.account.model.Account;
import com.brokerage_account_service.account.model.Stock;
import com.brokerage_account_service.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class AccountController {

       private final AccountService accountService ;

       @PostMapping
       public Account createAccount(@RequestBody Account account){
           return accountService.createAccount(account);
       }

       @GetMapping("/{id}")
       public Account getAccount(@PathVariable Long id){
           return accountService.getAccount(id);
       }

       @PostMapping("/{id}/stock")
       public Account addStock(@PathVariable Long id, @RequestBody Stock stock){
           return accountService.addStock(id,stock);
       }

       @GetMapping("/{id}/portfolio")
       public List<Stock> getPortfolio(@PathVariable Long id){
           return accountService.getPortfolio(id);
       }
}
