package com.brokerage_trading_service.trading.Controller;

import com.brokerage_trading_service.trading.Model.Transaction;
import com.brokerage_trading_service.trading.service.TradingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trade")
@RequiredArgsConstructor
public class TradingController {

    private final TradingService tradingService;

    @PostMapping
    public String trade(@RequestBody Transaction tx){
        tradingService.processTrade(tx);
        return "Trade submitted";
    }

    @GetMapping("/{accountId}")
    public List<Transaction> getTransaction(@PathVariable Long accountId){

        return tradingService.getTransactions(accountId);

    }

    @PostMapping("/trade/result")
    public String tradeWithResult(@RequestBody Transaction tx) throws Exception{
        return tradingService.processTradeWithResult(tx).get();
    }

}
