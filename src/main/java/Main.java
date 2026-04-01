import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args){
        Meat meat = new Meat(5, 100);
        Apple redApples = new Apple(10, 50, Colour.COLOR_RED);
        Apple greenApples = new Apple(8, 60, Colour.COLOR_GREEN);

        Food[] products = {meat, redApples, greenApples};
        ShoppingCart cart = new ShoppingCart(products);

        System.out.println("Без скидки: " + cart.getTotalPriсeWithoutSale());
        System.out.println("Со скидкой: " + cart.getTotalPriceWithSale());
        System.out.println("Вегитарианские без скидки: " + cart.getVegetarianTotalPriceWithoutSale());
    }
}
