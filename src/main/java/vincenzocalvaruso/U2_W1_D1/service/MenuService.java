package vincenzocalvaruso.U2_W1_D1.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vincenzocalvaruso.U2_W1_D1.Drink;
import vincenzocalvaruso.U2_W1_D1.Menu;
import vincenzocalvaruso.U2_W1_D1.Pizza;
import vincenzocalvaruso.U2_W1_D1.repository.DrinkRepository;
import vincenzocalvaruso.U2_W1_D1.repository.PizzaRepository;
import vincenzocalvaruso.U2_W1_D1.repository.ToppingRepository;

import java.util.List;

@Service
@Slf4j
public class MenuService {

    @Autowired
    private PizzaRepository pizzaRepo;
    @Autowired
    private DrinkRepository drinkRepo;
    @Autowired
    private ToppingRepository toppingRepo;
    @Autowired
    private Menu menu;


    public void popolaDatabase() {
        log.info("Inizializzazione database prodotti...");
        toppingRepo.saveAll(menu.getToppings());
        drinkRepo.saveAll(menu.getDrinks());
        pizzaRepo.saveAll(menu.getPizzas());
        log.info("Database popolato con successo!");
    }

    // Metodi di utilità per recuperare i prodotti pronti per gli ordini
    public List<Pizza> getPizzeSalvate() {
        return pizzaRepo.findAll();
    }

    public List<Drink> getDrinkSalvati() {
        return drinkRepo.findAll();
    }
}