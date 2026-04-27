package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    public static List<Product> getProducts() {
        List<Product> products = new ArrayList<>();

        try {
            FileReader fileReader = new FileReader("src/main/resources/products.csv");
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                String[] rows = line.split("\\|");

                String SKU = rows[0];
                String name = rows[1];
                Double price = Double.parseDouble(rows[2]);
                String department = rows[3];

                Product product = new Product(SKU, name, price, department);
                products.add(product);

            }
            bufferedReader.close();

        } catch (IOException ex) {
            System.out.println("Something went wrong with the file");
        } catch (Exception ex) {
            System.out.println("something went wrong");

        }
        return products;

//a
    }
}



