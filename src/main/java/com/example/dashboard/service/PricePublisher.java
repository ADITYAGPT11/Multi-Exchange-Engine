package com.example.dashboard.service;

import com.example.dashboard.model.PriceTick;

public interface PricePublisher {
    void publish(PriceTick tick);
}