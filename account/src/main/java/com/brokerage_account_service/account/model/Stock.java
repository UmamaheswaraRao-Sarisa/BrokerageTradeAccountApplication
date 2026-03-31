package com.brokerage_account_service.account.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stock {

    private String stockName;
    private int quantity;
    private double price;

}
