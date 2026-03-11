package service;

import data.Constants;
import models.TradeResult;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvExporterService {
    public static void export(List<TradeResult> results) {
        System.out.println("Exporting Trading Data to CSV");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(Constants.CSV_FILE))) {
            writer.write("User,Stock,Quantity,Type,Success,Timestamp\n");
            for (TradeResult r : results) {
                writer.write(
                        r.getRequest().userId() + "," +
                                r.getRequest().stockSymbol() + "," +
                                r.getExecutedQuantity() + "," +
                                r.getRequest().type() + "," +
                                r.isSuccess() + "," +
                                r.getTimestamp() + "\n"
                );
            }
            System.out.println("CSV Exported");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}