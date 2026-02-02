package vincenzocalvaruso.U2_W1_D1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PizzeriaConfig {

    //------------------- Topping Beans -------------------
    @Bean
    public Topping prosciuttoBean() {
        // Ordine: "Nome", Calorie, Prezzo
        return new Topping("Ham", 35, 0.99);
    }

    @Bean
    public Topping patatineBean() {
        return new Topping("Fried Potato", 82, 0.99);
    }

    @Bean
    public Topping pinapplesBean() {
        return new Topping("Pinapple", 24, 0.79);
    }

    @Bean
    public Topping cheesessBean() {
        return new Topping("Cheese", 92, 0.69);
    }

    @Bean
    public Topping onionsBean() {
        return new Topping("Onion", 22, 0.69);
    }

    @Bean
    public Topping salamiBean() {
        return new Topping("Salami", 86, 0.99);
    }

//------------------- Drink Beans -------------------

    @Bean
    public Drink colaBean() {
        return new Drink("Cola cola", 140, 1.50);
    }

    @Bean
    public Drink ceresBean() {
        return new Drink("Ceres", 61, 2.50);
    }

    @Bean
    public Drink JegeBombBean() {
        return new Drink("JegerBomb", 210, 8.00);
    }

    //------------------- Pizze Beans -------------------
    @Bean
    public Pizza pizzaMargherita() {
        return new Pizza("Pizza Margherita", 1104, 4.99);
    }

    public Pizza pizzaDoubleCheese(Pizza pizzaMargherita) {
        Pizza p = new Pizza("Pizza Margherita con doppia mozzarella", pizzaMargherita.getCalorie(), pizzaMargherita.getPrezzo());
        p.addTopping(cheesessBean());
        return p;
    }

    @Bean
    public Pizza hawaiianPizza(Pizza pizzaMargherita) {
        Pizza p = new Pizza("Hawaiian Pizza", pizzaMargherita.getCalorie(), pizzaMargherita.getPrezzo());
        p.addTopping(prosciuttoBean());
        p.addTopping(pinapplesBean());
        return p;
    }

    @Bean
    public Pizza salamiPizza(Pizza pizzaMargherita) {
        Pizza p = new Pizza("Salami Pizza", pizzaMargherita.getCalorie(), pizzaMargherita.getPrezzo());
        p.addTopping(salamiBean());
        return p;
    }

    @Bean
    public Pizza salamiAndPotatoPizza(Pizza pizzaMargherita) {
        Pizza p = new Pizza("Salami and Fried Potato Pizza", pizzaMargherita.getCalorie(), pizzaMargherita.getPrezzo());
        p.addTopping(salamiBean());
        p.addTopping(patatineBean());
        return p;
    }

    @Bean
    public Pizza margheritaXLBean(Pizza pizzaMargherita) {
        Pizza xl = new Pizza("Pizza Margherita", pizzaMargherita.getCalorie(), pizzaMargherita.getPrezzo());
        xl.makeXL(true);
        return xl;
    }

    @Bean
    public Pizza salamiPotatoXLBean(Pizza pizzaMargherita) {
        // Uso il nome originale e poi makeXL aggiungerà solo il:  "(XL)"
        Pizza xl = new Pizza("Salami and Fried Potato Pizza", pizzaMargherita.getCalorie(), pizzaMargherita.getPrezzo());
        xl.addTopping(salamiBean());
        xl.addTopping(patatineBean());
        xl.makeXL(true);
        return xl;
    }

    //------------------- Menù Beans -------------------

    @Bean
    public Menu getMenu() {
        Menu completo = new Menu();

        completo.getPizzas().add(pizzaMargherita());
        completo.getPizzas().add(pizzaDoubleCheese(pizzaMargherita()));
        completo.getPizzas().add(salamiPizza(pizzaMargherita()));
        completo.getPizzas().add(hawaiianPizza(pizzaMargherita()));
        completo.getPizzas().add(salamiAndPotatoPizza(pizzaMargherita()));
        completo.getPizzas().add(margheritaXLBean(pizzaMargherita()));
        completo.getPizzas().add(salamiPotatoXLBean(pizzaMargherita()));

        System.out.println("------------------- Toppings -------------------");
        completo.getToppings().add(prosciuttoBean());
        completo.getToppings().add(onionsBean());
        completo.getToppings().add(salamiBean());
        completo.getToppings().add(cheesessBean());
        completo.getToppings().add(pinapplesBean());
        System.out.println("------------------- Drinks -------------------");
        completo.getDrinks().add(colaBean());
        completo.getDrinks().add(ceresBean());
        completo.getDrinks().add(JegeBombBean());
        return completo;
    }
}
