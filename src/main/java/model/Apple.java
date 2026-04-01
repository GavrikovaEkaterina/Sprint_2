package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food { // убрала implements Discountable

   private String color; // Сделала private вместо public

    public Apple(int amount, double price, String color) {
        super(amount, price, true);
        this.color = color;
    }

    @Override
    public double getDiscount(){
        if(Colour.COLOR_RED.equals(color)) {
            return Discount.SALE;
        } else {
            return 0;
        }
    }

}
