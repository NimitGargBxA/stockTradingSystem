package models;

import java.util.concurrent.atomic.AtomicInteger;

public class Stock {
    private final String symbol;
    private final String name;
    private final AtomicInteger availableQuantity;

    public Stock(String symbol, String name, int quantity) {
        this.symbol = symbol;
        this.name = name;
        this.availableQuantity = new AtomicInteger(quantity);
    }

    public String getSymbol() { return symbol; }
    public String getName() { return name; }
    public int getAvailableQuantity() { return availableQuantity.get(); }

    public boolean buy(int qty) {
        while (true) {
            int current = availableQuantity.get();
            if (current < qty) return false;
            if (availableQuantity.compareAndSet(current, current - qty)) return true;
        }
    }

    public void sell(int qty) {
        availableQuantity.addAndGet(qty);
    }
}
