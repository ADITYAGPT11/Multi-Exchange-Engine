package com.example.dashboard.exchange;

public interface ExchangeClient {
    void connect();
    void subscribe(String symbol);
}