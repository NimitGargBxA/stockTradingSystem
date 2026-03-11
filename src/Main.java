import data.Constants;
import models.Stock;
import models.TradeRequest;
import models.TradeResult;
import service.*;
import worker.TradeWorker;

import static data.Constants.POISON;

void main() throws Exception {
    long start = System.nanoTime();

    StockService stockService = new StockService();
    stockService.addStock(new Stock("MSFT", "Microsoft", 500));
    stockService.addStock(new Stock("AMZN", "Amazon", 750));
    stockService.addStock(new Stock("NVDA", "Nvidia", 1000));

    PortfolioService portfolioService = new PortfolioService();
    TradeService tradeService = new TradeService();
    ReportService reportService = new ReportService();

    BlockingQueue<TradeRequest> tradeQueue = new ArrayBlockingQueue<>(1000);
    ConcurrentLinkedQueue<TradeResult> results = new ConcurrentLinkedQueue<>();

    int noOfWorkers = Constants.THREAD_POOL_SIZE;
    ExecutorService executor = Executors.newFixedThreadPool(noOfWorkers);

    for (int i = 0; i < noOfWorkers; i++) {
        executor.submit(
                new TradeWorker(
                        tradeQueue,
                        stockService,
                        portfolioService,
                        results
                )
        );
    }

    List<String> stockSymbols = new ArrayList<>(stockService.getAllStocks().keySet());
    tradeService.generateTrades(
            Constants.NO_OF_USERS,
            Constants.NO_OF_TRADES,
            stockSymbols,
            tradeQueue
    );

    for (int i = 0; i < noOfWorkers; i++) {
        tradeQueue.put(POISON);
    }

    executor.shutdown();
    executor.awaitTermination(1, TimeUnit.MINUTES);

    List<TradeResult> resultList = new ArrayList<>(results);
    reportService.generateReports(resultList);

    CsvExporterService.export(resultList);

    long end = System.nanoTime();
    System.out.println("Execution Time: " + (end - start) / 1_000_000 + " ms");
}