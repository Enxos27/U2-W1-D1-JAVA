package vincenzocalvaruso.U2_W1_D1;

import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Drink extends MenuItem {
    public Drink(String nome, int calorie, double prezzo) {
        super(nome, calorie, prezzo);
    }
}