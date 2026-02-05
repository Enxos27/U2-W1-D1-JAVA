package vincenzocalvaruso.U2_W1_D1;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import vincenzocalvaruso.U2_W1_D1.repository.*;

import java.util.List;

@Component
@Slf4j
public class OrdineRunner implements CommandLineRunner {

    @Value("${costo.coperto}")
    private double prezzoCoperto;

    @Autowired
    private Menu menu; // Spring inietta il menu che hai già configurato
    @Autowired
    private PizzaRepository pizzaRepo;

    @Autowired
    private DrinkRepository drinkRepo;

    @Autowired
    private ToppingRepository toppingRepo;

    @Autowired
    private TavoloRepository tavoloRepo;
    @Autowired
    private OrdineRepository ordineRepo;

    @Override
    public void run(String... args) throws Exception {
        toppingRepo.saveAll(menu.getToppings());
        List<Drink> drinksSalvati = drinkRepo.saveAll(menu.getDrinks());
        List<Pizza> pizzeSalvate = pizzaRepo.saveAll(menu.getPizzas());

        log.info("Database popolato con successo!");

        System.out.println();
        System.out.println();

        // 2. TAVOLO
        Tavolo t = new Tavolo(null, 5, StatoTavolo.LIBERO);
        t = tavoloRepo.save(t); // Salvo e riassegno per avere l'ID

        // 3. ORDINE
        Ordine o = new Ordine(prezzoCoperto);
        o.setTavolo(t);
        o.setNumeroCoperti(4);

        // 4. AGGIUNGO GLI ELEMENTI PRESI DALLE LISTE "SALVATE"
        o.getItemOrdine().add(pizzeSalvate.get(1));
        o.getItemOrdine().add(drinksSalvati.get(1));

        // 5. SALVATAGGIO FINALE
        ordineRepo.save(o);

        log.info("--- ORDINE ACQUISITO ---");
        log.info("Tavolo: {} | Coperti: {}", t.getId(), o.getNumeroCoperti());
        log.info("Dettaglio prodotti:");

        // Ciclo gli elementi per stamparli uno per uno
        o.getItemOrdine().forEach(item -> {
            log.info("- {} : {}€", item.getNome(), String.format("%.2f", item.getPrezzo()));
        });

        log.info("-----------------------");
        log.info("Costo Coperto (a persona): {}€", String.format("%.2f", prezzoCoperto));
        log.info("TOTALE ORDINE: {}€", String.format("%.2f", o.getImportoTotale()));


        System.out.println();
        System.out.println();
        // Test Query 1: Ricerca per nome
        List<Pizza> margherite = pizzaRepo.findByNome("Pizza Margherita");
        System.out.println("Pizze Margherita trovate: " + margherite.size());

        // Test Query 2: Ricerca per calorie (Custom JPQL)
        int limiteCalorie = 1200;
        List<Pizza> pizzeLight = pizzaRepo.findByCalorieLowerThan(limiteCalorie);
        System.out.println("Pizze con meno di " + limiteCalorie + " calorie:");
        pizzeLight.forEach(p -> System.out.println("- " + p.getNome() + " (" + p.getCalorie() + " kcal)"));

        // Test Extra: Conteggio
        long quanteSalami = pizzaRepo.countByNomeContaining("Salami");
        System.out.println("Numero di pizze al salame in menu: " + quanteSalami);

        System.out.println();
        System.out.println();
    }
}

