package com.example.dashboard.mapper;

import com.example.dashboard.model.PriceTick;
import org.json.JSONObject;

public class BinancePriceMapper {

    public static PriceTick map(String message) {

        JSONObject json = new JSONObject(message);

        return new PriceTick.Builder()
                .exchange("BINANCE")
                .symbol(json.getString("s"))
                .bidPrice(Double.parseDouble(json.getString("b")))
                .askPrice(Double.parseDouble(json.getString("a")))
                .timestamp(System.currentTimeMillis())
                .build();
    }
}