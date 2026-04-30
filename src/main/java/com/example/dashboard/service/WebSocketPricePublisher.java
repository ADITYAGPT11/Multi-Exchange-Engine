package com.example.dashboard.service;

import com.example.dashboard.model.PriceTick;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class WebSocketPricePublisher implements PricePublisher {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketPricePublisher(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void publish(PriceTick tick) {
        messagingTemplate.convertAndSend("/topic/prices", tick);
    }
}