package com.example.dashboard.model;

public class PriceTick {

    private final String exchange;
    private final String symbol;
    private final double bidPrice;
    private final double askPrice;
    private final long timestamp;

    private PriceTick(Builder builder) {
        this.exchange = builder.exchange;
        this.symbol = builder.symbol;
        this.bidPrice = builder.bidPrice;
        this.askPrice = builder.askPrice;
        this.timestamp = builder.timestamp;
    }

    public String getExchange() { return exchange; }
    public String getSymbol() { return symbol; }
    public double getBidPrice() { return bidPrice; }
    public double getAskPrice() { return askPrice; }
    public long getTimestamp() { return timestamp; }

    public static class Builder {
        private String exchange;
        private String symbol;
        private double bidPrice;
        private double askPrice;
        private long timestamp;

        public Builder exchange(String exchange) {
            this.exchange = exchange;
            return this;
        }

        public Builder symbol(String symbol) {
            this.symbol = symbol;
            return this;
        }

        public Builder bidPrice(double bidPrice) {
            this.bidPrice = bidPrice;
            return this;
        }

        public Builder askPrice(double askPrice) {
            this.askPrice = askPrice;
            return this;
        }

        public Builder timestamp(long timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public PriceTick build() {
            return new PriceTick(this);
        }
    }
}