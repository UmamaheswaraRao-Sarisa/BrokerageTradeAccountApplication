package com.brokerage_trading_service.trading.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockRequest {
    private String stockName;
    private int quantity;
    private double price;
}
