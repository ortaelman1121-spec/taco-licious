package com.pluralsight;

import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManager {
    //declare the field, stores the location of our receipts folder
    private String receiptFolder;

    public ReceiptFileManager() {
        this.receiptFolder = "receipts";
        //represent the folder we want to work with
        File folder = new File(receiptFolder);
        //physically create the folder
        folder.mkdirs();
    }

    private String generateFileName() {
        //retrieve the computers current date and time
        LocalDateTime now = LocalDateTime.now();
        //define how we want the date and time to look
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        //apply our formatting rules to the current date and time
        String fileName = now.format(formatter);

        //return the filename with its extension
        return fileName + ".txt";
    }

    public void saveReceipt(Order order) {
        //generate a name for the customers receipt
        String fileName = generateFileName();
        //specify where the receipt file will be saved
        File receiptFile = new File(receiptFolder, fileName);
        //number used when a receipt filename already exists
        int counter = 1;

        while (receiptFile.exists()) {

            //add a number to the original filename
            String newName = fileName.replace(".txt", "_" + counter + ".txt");

            //update the proposed file location
            receiptFile = new File(receiptFolder, newName);

            //increase the number for the next attempt
            counter++;
        }

        try (FileWriter writer = new FileWriter(receiptFile)) {

            //write the customers receipt
            writer.write(order.getDescription());

        } catch (IOException e) {
            //display an error if saving fails
            System.out.println("Error saving receipt");

        }
    }
}
