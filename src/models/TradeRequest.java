package models;

public record TradeRequest(String userId, String stockSymbol, int quantity, TradeType type) {
    public enum TradeType {BUY, SELL}
}
