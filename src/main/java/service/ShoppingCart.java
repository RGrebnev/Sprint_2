package service;

import model.Food;

public class ShoppingCart {
    private Food[] cart;

    public ShoppingCart(Food[] cart) {
        this.cart = cart;
    }

    public double getSumWithoutDiscount() {
        double sum = 0;
        for (int i = 0; i < cart.length; i++) {
            sum += cart[i].getPrice();
        }
        return sum;
    }

    public double getSumWithDiscount() {
        double sum = 0;
        for (int i = 0; i < cart.length; i++) {
            if(cart[i].getDiscount() > 0) {
                sum += cart[i].getPrice()*cart[i].getDiscount()/100;
            } else {
                sum += cart[i].getPrice();
            }
        }
        return sum;
    }

    public double getSumVegetarian() {
        double sum = 0;
        for (int i = 0; i < cart.length; i++) {
            if(cart[i].isVegetarian()) {
                sum += cart[i].getPrice();
            }
        }
        return sum;
    }

}
