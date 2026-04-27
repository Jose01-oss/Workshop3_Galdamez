package org.example;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();
        List<Product> products = FileManager.getProducts();

        while (true){
            System.out.println("---Store home screen--- ");
            System.out.println("1. Display products ");
            System.out.println("2. Display cart ");
            System.out.println("3. Exit");
            System.out.println("---choose an option ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice){
                case 1:
                    System.out.println(products);
                    while (true){
                        System.out.println("1. Search or filter the list of products ");
                        System.out.println("2. Add product to cart");
                        System.out.println("3. Go back to main menu");
                        System.out.println("---Chose an option---");

                        int choice2 = Integer.parseInt(scanner.nextLine());
                        switch (choice2){
                            case 1:
                                while (true){
                                    System.out.println("---List of filters---");
                                    System.out.println("1. sort products by price range");
                                    System.out.println("2. search product by name");
                                    System.out.println("3. search product by department");
                                    System.out.println("4. Go back to main menu");

                                    int choice3 = Integer.parseInt(scanner.nextLine());
                                    if (choice3 == 1){
                                        System.out.println("What is the minimum price? ");
                                        int minPrice = Integer.parseInt(scanner.nextLine());
                                        System.out.println("What is the maximum price? ");
                                        int maxPrice = Integer.parseInt(scanner.nextLine());


                                        if (minPrice > maxPrice){
                                            System.out.println("Minimum price has to be lower the maximum price!");
                                        }
                                        else {
                                            searchByPriceRange(products, minPrice, maxPrice);

                                        }
                                        break;

                                    } else if (choice3 == 2) {
                                            System.out.println("what is the name of the product");
                                            String name = scanner.nextLine();

                                            searchByName(products, name);
                                            break;

                                    } else if (choice3 == 3) {
                                        System.out.println("What department do you want to search in? ");
                                        String department = scanner.nextLine();

                                        searchByDepartment(products, department);
                                        break;

                                    } else if (choice3 == 4) {
                                        break;

                                    }


                                }
                                break;
                            case 2:
                                System.out.println("What product do you want to add to the cart");
                                String productToAdd = scanner.nextLine();
                                boolean found = false;

                                for(Product product : products){
                                    if (product.getName().equalsIgnoreCase(productToAdd)) {
                                        cart.addToCart(product);
                                        System.out.println("--Product added to your cart--");
                                        found = true;
                                        break;
                                    }

                                }
                                  if(found == false){
                                System.out.println("Sorry we don't have that product");
                                break;
                                }


                        }
                        if (choice2 == 3){
                            break;
                        }


                    }
                    break;

                case 2:
                    System.out.println("---Cart---");
                    System.out.println(cart.cart);

                    System.out.println("---Total---");
                    System.out.println(cart.getPrice());

                    System.out.println("Press 1 to remove items from cart");
                    System.out.println("Press 2 to go back");
                    int choice1 = scanner.nextInt();
                    scanner.nextLine();

                    if (choice1 == 1){
                        System.out.println("what item do you want to remove from your car?");
                        String remove = scanner.nextLine();
                        cart.removeFromCart(remove);
                        break;

                    }
                    if (choice1 == 2){
                        break;
                    }








                case 3:
                    System.exit(0);
            }



        }

    }
    public static void searchByPriceRange(List<Product> products, double minPrice, double maxPrice){
        for(Product product : products){
            if(product.getPrice() >= minPrice && product.getPrice() <= maxPrice){
                System.out.println(product);
            }

        }


    }
    public static void searchByName(List<Product>products , String name) {
        boolean found = false;

            for (Product product : products) {
                if (product.getName().equalsIgnoreCase(name)) {
                    System.out.println(product.toString());
                    found = true;

                }

            }
            if (found == false) {
                System.out.println("Sorry we don't have that product");
            }



    }
    public static void searchByDepartment(List<Product>products, String department){
        boolean found = false;

        for (Product product : products){
            if (product.getDepartment().equalsIgnoreCase(department)){
                System.out.println(product.toString());
                found = true;

            }
        }
        if (found == false){
            System.out.println("That is not one of our departments!!");

        }

    }


}
//aa