package worker;

import models.Stock;
import models.TradeRequest;
import models.TradeResult;
import models.UserPortfolio;
import service.PortfolioService;
import service.StockService;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;

import static data.Constants.POISON;

public class TradeWorker implements Runnable {
    private final BlockingQueue<TradeRequest> queue;
    private final StockService stockService;
    private final PortfolioService portfolioService;
    private final ConcurrentLinkedQueue<TradeResult> results;

    public TradeWorker(
            BlockingQueue<TradeRequest> queue,
            StockService stockService,
            PortfolioService portfolioService,
            ConcurrentLinkedQueue<TradeResult> results) {
        this.queue = queue;
        this.stockService = stockService;
        this.portfolioService = portfolioService;
        this.results = results;
    }

    @Override
    public void run() {
        try {
            while (true) {
                TradeRequest request = queue.take();

                if(request == POISON){
                    break;
                }

                Stock stock = stockService.getStock(request.stockSymbol());

                if (stock == null) {
                    results.add(new TradeResult(request, false, 0));
                    continue;
                }

                UserPortfolio portfolio = portfolioService.getPortfolio(request.userId());

                boolean success;
                int executed = 0;

                if (request.type() == TradeRequest.TradeType.BUY) {
                    success = stock.buy(request.quantity());
                    if (success) {
                        portfolio.buy(request.stockSymbol(), request.quantity());
                        executed = request.quantity();
                    }
                } else {
                    success = portfolio.sell(request.stockSymbol(), request.quantity());
                    if (success) {
                        stock.sell(request.quantity());
                        executed = request.quantity();
                    } else {
                        System.out.println("Not enough " + request.stockSymbol() + " shares to sell");
                    }
                }
                results.add(new TradeResult(request, success, executed));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}