package vincenzocalvaruso.U2_W1_D1;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
public class Pizza extends MenuItem {
    @ManyToMany(fetch = FetchType.EAGER)
    private List<Topping> toppings = new ArrayList<>();

    public Pizza(String nome, int calorie, double prezzo) {
        super(nome, calorie, prezzo);
    }

    public void addTopping(Topping topping) {
        this.toppings.add(topping);
    }

    public void makeXL(boolean isXL) {
        if (isXL) {
            this.setNome(getNome() + "(XL)");
            this.setPrezzo(getPrezzo() + 3);
            this.setCalorie((int) (getCalorie() + 110.20));
        }
    }

    public int getTotaleCalorie() {
        // Inizio dalle calorie base della pizza (es. 1104 della margherita)
        int totale = super.getCalorie();

        // Ciclo i topping e sommo le loro calorie
        for (Topping t : toppings) {
            totale += t.getCalorie();
        }
        return totale;
    }

    @Override
    public double getPrezzo() {
        // Uso super.getPrezzo() per prendere il costo base della pizza (es. 4.99)
        double totale = super.getPrezzo();

        // Sommo i prezzi dei singoli topping
        for (Topping t : toppings) {
            totale += t.getPrezzo();
        }
        return totale;
    }
}
