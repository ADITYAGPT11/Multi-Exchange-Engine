package com.example.dashboard.factory;

import com.example.dashboard.exchange.ExchangeClient;
import com.example.dashboard.exchange.binance.BinanceClient;
import com.example.dashboard.service.PricePublisher;

public class ExchangeFactory {

    public static ExchangeClient createBinanceClient(PricePublisher publisher) {
        return new BinanceClient(publisher);
    }
}