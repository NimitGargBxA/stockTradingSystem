package service;

import models.TradeResult;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {
    public void generateReports(List<TradeResult> results) {
        System.out.println("-------------------------------------------------------");
        System.out.println("-------------------------------------------------------");
        long totalSuccess = results.stream().filter(TradeResult::isSuccess).count();
        System.out.println("Total Successful Trades: " + totalSuccess);

        Map<String, Integer> qtyPerStock = results.stream()
                .filter(TradeResult::isSuccess)
                .collect(Collectors.groupingBy(r -> r.getRequest().stockSymbol(),
                        Collectors.summingInt(TradeResult::getExecutedQuantity)));
        System.out.println("Quantity traded per stock: " + qtyPerStock);

        String mostTraded = qtyPerStock.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey).orElse("None");
        System.out.println("Most traded stock: " + mostTraded);

        Map<String, Long> tradesPerUser = results.stream()
                .filter(TradeResult::isSuccess)
                .collect(Collectors.groupingBy(r -> r.getRequest().userId(),
                        Collectors.counting()));
        System.out.println("Trades per user: " + tradesPerUser);
        System.out.println("-------------------------------------------------------");
        System.out.println("-------------------------------------------------------");
    }
}
