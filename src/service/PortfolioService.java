package service;

import models.UserPortfolio;
import java.util.concurrent.ConcurrentHashMap;

public class PortfolioService {
    private final ConcurrentHashMap<String, UserPortfolio> portfolios = new ConcurrentHashMap<>();

    public UserPortfolio getPortfolio(String userId) {
        return portfolios.computeIfAbsent(userId, UserPortfolio::new);
    }
}
