package vincenzocalvaruso.U2_W1_D1;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor // Questo serve a JPA (costruttore vuoto)
public class Topping extends MenuItem {

    public Topping(String nome, int calorie, double prezzo) {
        super(nome, calorie, prezzo);
    }
}