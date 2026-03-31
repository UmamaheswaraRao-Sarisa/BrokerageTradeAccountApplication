package com.brokerage_account_service.account.model;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    private Long accountId;
    private String userName;
    private double balance;

    @Builder.Default
    private List<Stock> portfolio = new ArrayList<>();

}
