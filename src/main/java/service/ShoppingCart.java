package service;

import model.Discountable;
import model.Food;


public class ShoppingCart {
public Food[] product;

public ShoppingCart(Food[] product) {
    this.product = product;
}

public double getTotalPriseWithoutSale(){ // Получить общую сумму товаров без скидки
    double total = 0;
    for (int i = 0; i < product.length; i++) {
        total = total + product[i].getGeneralPrice();
    }
    return total;
}

public double getTotalPriceWithSale(){ // Получить общую сумму со скидкой
    double total = 0;
    for (int i = 0; i < product.length; i++) {
        double prise = product[i].getGeneralPrice();
        double sale = product[i].getDiscount();
        total = total + prise * (1 - sale/100);
    }
    return total;
}

public double getVegetarianTotalPriceWithoutSale() {
    double total = 0;
    for (int i = 0; i < product.length; i++) {
        if (product[i].isVegetarian()) {
            total = total + product[i].getGeneralPrice();
        }
    }
    return total;
}

}
