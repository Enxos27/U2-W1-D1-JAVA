package vincenzocalvaruso.U2_W1_D1;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Topping extends MenuItem {
    public Topping(String nome, int calorie, double prezzo) {
        super(nome, calorie, prezzo);
    }
}
