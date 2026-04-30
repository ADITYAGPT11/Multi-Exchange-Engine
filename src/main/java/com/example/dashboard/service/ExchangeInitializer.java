package com.example.dashboard.service;

import com.example.dashboard.exchange.ExchangeClient;
import com.example.dashboard.factory.ExchangeFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ExchangeInitializer implements CommandLineRunner {

    private final PricePublisher publisher;

    public ExchangeInitializer(PricePublisher publisher) {
        this.publisher = publisher;
    }

    @Override
    public void run(String... args) {

        ExchangeClient client = ExchangeFactory.createBinanceClient(publisher);

        client.connect();
        client.subscribe("BTCUSDT");
    }
}