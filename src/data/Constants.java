package data;

import models.TradeRequest;

public class Constants {
    public static final int THREAD_POOL_SIZE = 10;
    public static final String CSV_FILE = "trade_report.csv";
    public static final int NO_OF_USERS = 30;
    public static final int NO_OF_TRADES = 150;
    public static final TradeRequest POISON =
            new TradeRequest("STOP","STOP",0,TradeRequest.TradeType.BUY);
}