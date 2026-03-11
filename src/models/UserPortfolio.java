package models;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class UserPortfolio {
    private final String userId;
    private final ConcurrentHashMap<String, AtomicInteger> holdings = new ConcurrentHashMap<>();

    public UserPortfolio(String userId) {
        this.userId = userId;
    }

    public String getUserId() { return userId; }

    public void buy(String stockSymbol, int qty) {
        holdings.computeIfAbsent(stockSymbol, k -> new AtomicInteger(0)).addAndGet(qty);
    }

    public boolean sell(String stockSymbol, int qty) {
        AtomicInteger current = holdings.get(stockSymbol);
        if (current == null) return false;

        while (true) {
            int value = current.get();

            if (value < qty) {
                return false;
            }

            if (current.compareAndSet(value, value - qty)) {
                return true;
            }
        }
    }

    public int getHolding(String stockSymbol) {
        return holdings.getOrDefault(stockSymbol, new AtomicInteger(0)).get();
    }
}
