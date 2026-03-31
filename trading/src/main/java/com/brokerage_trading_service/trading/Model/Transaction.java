package com.brokerage_trading_service.trading.Model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    private Long accountID;
    private String stockName;
    private int quantity;
    private double price;
    private String type;



}
