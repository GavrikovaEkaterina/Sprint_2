package model;

public class Meat extends Food { // убрала implements Discountable

    public Meat(int amount, double price){
        super(amount, price, false);
    }

    @Override
    public double getDiscount(){
        return 0;
    }
}
