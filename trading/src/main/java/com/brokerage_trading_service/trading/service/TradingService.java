package com.brokerage_trading_service.trading.service;

import com.brokerage_trading_service.trading.Model.Transaction;
import com.brokerage_trading_service.trading.dto.StockRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
public class TradingService {

    private Map<Long, List<Transaction>> transactionMap = new ConcurrentHashMap<>();

    private Map<Long, Double> balanceMap = new ConcurrentHashMap<>();

    private ExecutorService executor = Executors.newFixedThreadPool(5);

    public final RestTemplate restTemplate;

    public TradingService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

//    public void processTrade(Transaction tx){
//        executor.submit(() ->{
//            transactionMap.computeIfAbsent(tx.getAccountID(), k -> new ArrayList<>()).add(tx);
//
//            System.out.println("Processed: " + tx.getStockName() + " by Thread: " + Thread.currentThread().getName());
//
//        });
//    }



    public void processTrade(Transaction tx){

        executor.submit(() -> { synchronized(this){
            double balance = balanceMap.getOrDefault(tx.getAccountID(), 1000.0);

            double cost = tx.getPrice() * tx.getQuantity();

            String url = "http://localhost:8081/account/"+tx.getAccountID()+"/stock";

            if(tx.getType().equals("BUY")){
                if(balance >= cost){

                    StockRequest stock = new StockRequest();
                    stock.setStockName(tx.getStockName());
                    stock.setQuantity(tx.getQuantity());
                    stock.setPrice(tx.getPrice());

                    restTemplate.postForObject(url,stock,Object.class);

                    balance -= cost;
                    balanceMap.put(tx.getAccountID(), balance);
                    transactionMap.computeIfAbsent(tx.getAccountID(), k -> new ArrayList<>()).add(tx);


                    System.out.println("BUY SUCCESS BY "+ Thread.currentThread().getName());
                }
                else{
                    System.out.println("Insufficient balance");
                }
            }
            else if(tx.getType().equals("SELL")){
                balance += cost;
                balanceMap.put(tx.getAccountID(),balance);

                transactionMap.computeIfAbsent(tx.getAccountID(), k -> new ArrayList<>()).add(tx);

                System.out.println("SELL SUCCESS "+ tx.getStockName() + " | Thread: "+ Thread.currentThread().getName());

            }
        }
        });

    }

    public Future<String> processTradeWithResult(Transaction tx){
        return executor.submit(() -> {
            synchronized (this){
                double balance = balanceMap.getOrDefault(tx.getAccountID(), 1000.0);

                double cost = tx.getPrice()* tx.getPrice();

                if("BUY".equalsIgnoreCase(tx.getType())){
                    if(balance<cost){
                        return "Insufficient balance";
                    }
                    balance -= cost;
                    balanceMap.put(tx.getAccountID(), balance);
                }
                else if("SELL".equalsIgnoreCase(tx.getType())){
                    balance += cost;
                    balanceMap.put(tx.getAccountID(), balance);
                }
                transactionMap.computeIfAbsent(tx.getAccountID(), k -> new ArrayList<>()).add(tx);

                return "Trade completed for "+ tx.getStockName()+ " | Balance: "+ balance;
            }
        });
    }

    public List<Transaction> getTransactions(Long accountId){
        return transactionMap.getOrDefault(accountId, new ArrayList<>());
    }

    public double getBalance(Long accountId){
        return balanceMap.getOrDefault(accountId, 10000.0);
    }

    public void shutdown(){
        executor.shutdown();
    }

}
