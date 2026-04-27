package org.example;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    public List<Product> cart = new ArrayList<>();


    public  void addToCart(Product product){
        cart.add(product);
        System.out.println(product.getName());

    }

    public double getPrice(){
        double total = 0;

        for (Product product : cart){
            total += product.getPrice();
        }
        return total;

    }
    public void removeFromCart(String name){
        boolean found = false;

        for (int i = 0; i < cart.size(); i++){
            if (cart.get(i).getName().equalsIgnoreCase(name)){
                System.out.println(cart.get(i).getName() + "has been removed");
                cart.remove(i);
                found =true;
                break;

            }
        }
        if (found == false){
            System.out.println("You don't have that product on your cart");
        }
    }


//a
}

