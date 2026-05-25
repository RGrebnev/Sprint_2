package service;

import model.Food;

public class ShoppingCart {
    private Food[] cart;

    private double getTotalPrice(Food food) {
        return food.getPrice()*food.getAmount();
    }

    private double getTotalPriceDiscount(Food food) {
        return getTotalPrice(food) - getTotalPrice(food)*food.getDiscount()/100;
    }

    public ShoppingCart(Food[] cart) {
        this.cart = cart;
    }

    public double getSumWithoutDiscount() {
        double sum = 0;
        for (int i = 0; i < cart.length; i++) {
            sum += getTotalPrice(cart[i]);
        }
        return sum;
    }

    public double getSumWithDiscount() {
        double sum = 0;
        for (int i = 0; i < cart.length; i++) {
            if(cart[i].getDiscount() > 0) {
                sum += getTotalPriceDiscount(cart[i]);
            } else {
                sum += getTotalPrice(cart[i]);
            }
        }
        return sum;
    }

    public double getSumVegetarian() {
        double sum = 0;
        for (int i = 0; i < cart.length; i++) {
            if(cart[i].isVegetarian()) {
                sum += getTotalPrice(cart[i]);
            }
        }
        return sum;
    }

}
