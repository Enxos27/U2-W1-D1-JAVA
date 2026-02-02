package vincenzocalvaruso.U2_W1_D1;

import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<Pizza> pizzas = new ArrayList<>();
    private List<Topping> toppings = new ArrayList<>();
    private List<Drink> drinks = new ArrayList<>();

    public List<Pizza> getPizzas() {
        return pizzas;
    }

    public void setPizzas(List<Pizza> pizzas) {
        this.pizzas = pizzas;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public List<Drink> getDrinks() {
        return drinks;
    }

    public void setDrinks(List<Drink> drinks) {
        this.drinks = drinks;
    }
}
