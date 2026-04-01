package service;

// Убрала импорт model.Discountable
import model.Food;


public class ShoppingCart {
    private Food[] product; // сделала private

    public ShoppingCart(Food[] product) { //добавлены отступы
        this.product = product;
}

public double getTotalPriсeWithoutSale(){ // Получить общую сумму товаров без скидки Исправлена опечатка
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
