package service;

import models.Stock;
import java.util.concurrent.ConcurrentHashMap;

public class StockService {
    private final ConcurrentHashMap<String, Stock> stocks = new ConcurrentHashMap<>();

    public void addStock(Stock stock) {
        stocks.put(stock.getSymbol(), stock);
    }

    public Stock getStock(String symbol) {
        return stocks.get(symbol);
    }

    public ConcurrentHashMap<String, Stock> getAllStocks() {
        return stocks;
    }
}
