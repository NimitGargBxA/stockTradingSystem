package service;

import models.TradeRequest;

import java.util.*;
import java.util.concurrent.*;

public class TradeService {
    public void generateTrades(int numberOfUsers, int numberOfTrades, List<String> stockSymbols,
                               BlockingQueue<TradeRequest> queue) throws InterruptedException {
        List<String> userIds = new ArrayList<>();
        for (int i = 1; i <= numberOfUsers; i++) {
            userIds.add("Trader-" + i);
        }

        Random random = new Random();
        for (int i = 0; i < numberOfTrades; i++) {
            String userId = userIds.get(random.nextInt(userIds.size()));
            String symbol = stockSymbols.get(random.nextInt(stockSymbols.size()));

            int quantity = random.nextInt(50) + 1;

            TradeRequest.TradeType type =
                    random.nextBoolean()
                            ? TradeRequest.TradeType.BUY
                            : TradeRequest.TradeType.SELL;
            System.out.println("Generated New Trade for type: " + type + " Stock: " + symbol +
                    " Quantity: " + quantity);
            queue.put(new TradeRequest(userId, symbol, quantity, type));
        }
    }
}
