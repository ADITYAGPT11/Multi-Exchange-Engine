package com.example.dashboard.exchange.binance;

import com.example.dashboard.exchange.ExchangeClient;
import com.example.dashboard.mapper.BinancePriceMapper;
import com.example.dashboard.model.PriceTick;
import com.example.dashboard.service.PricePublisher;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.util.concurrent.CompletionStage;

public class BinanceClient implements ExchangeClient {

    private WebSocket webSocket;
    private final PricePublisher publisher;

    public BinanceClient(PricePublisher publisher) {
        this.publisher = publisher;
    }

    @Override
    public void connect() {
        HttpClient client = HttpClient.newHttpClient();

        System.out.println("Connecting to Binance...");

        webSocket = client.newWebSocketBuilder()
                .buildAsync(
                        URI.create("wss://stream.binance.com:9443/ws/btcusdt@bookTicker"),
                        new BinanceListener()
                )
                .join();
    }

    // ❌ Not needed for now (we are using direct stream)
    @Override
    public void subscribe(String symbol) {
        // Do nothing for now
    }

    private class BinanceListener implements WebSocket.Listener {

        @Override
        public void onOpen(WebSocket webSocket) {
            System.out.println("Connected to Binance WebSocket");
            webSocket.request(1);
        }

        @Override
        public CompletionStage<?> onText(WebSocket webSocket, CharSequence data, boolean last) {
            try {
                // ✅ Convert to your standard model
                PriceTick tick = BinancePriceMapper.map(data.toString());

                // ✅ Publish to WebSocket (Spring → React)
                publisher.publish(tick);

            } catch (Exception e) {
                System.err.println("Error parsing Binance message: " + e.getMessage());
            }

            webSocket.request(1);
            return null;
        }

        @Override
        public void onError(WebSocket webSocket, Throwable error) {
            System.err.println("WebSocket Error: " + error.getMessage());
        }
    }
}