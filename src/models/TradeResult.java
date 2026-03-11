package models;

import java.time.LocalDateTime;

public class TradeResult {
    private final TradeRequest request;
    private final boolean success;
    private final int executedQuantity;
    private final LocalDateTime timestamp;

    public TradeResult(TradeRequest request, boolean success, int executedQuantity) {
        this.request = request;
        this.success = success;
        this.executedQuantity = executedQuantity;
        this.timestamp = LocalDateTime.now();
    }

    public TradeRequest getRequest() { return request; }
    public boolean isSuccess() { return success; }
    public int getExecutedQuantity() { return executedQuantity; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
