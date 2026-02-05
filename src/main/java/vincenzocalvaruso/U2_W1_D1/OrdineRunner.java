package vincenzocalvaruso.U2_W1_D1;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import vincenzocalvaruso.U2_W1_D1.service.*;

import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class OrdineRunner implements CommandLineRunner {

    @Autowired
    private MenuService menuService;
    @Autowired
    private OrdineService ordineService;
    @Autowired
    private TavoloService tavoloService;
    @Autowired
    private PizzaService pizzaService;
    @Autowired
    private DrinkService drinkService;

    @Value("${costo.coperto}")
    private double prezzoCoperto;

    @Override
    public void run(String... args) throws Exception {
        // 1. Popolo i prodotti (Pizze, Drink, Topping)
        menuService.popolaDatabase();

        // 2. Creo e salvo un tavolo usando il Service
        Tavolo t = tavoloService.salvaTavolo(new Tavolo(null, 6, StatoTavolo.LIBERO));

        // 3. Creo l'ordine
        List<MenuItem> carrello = new ArrayList<>();
        carrello.add(pizzaService.cercaPerNome("Pizza Margherita").get(0));
        carrello.add(drinkService.cercaPerNome("Ceres").get(0));

        Ordine o = ordineService.creaNuovoOrdine(2, t, carrello, prezzoCoperto);
        log.info("Ordine {} salvato per il tavolo {}", o.getId(), t.getId());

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

        // 4 Query tramite il PizzaService (Esercizio #2)
        log.info("RISULTATI QUERY:");
        log.info("Ricerca pizze con meno di 2000 calorie: {}", pizzaService.cercaPizzeLight(2000).size());

        log.info("Pizze con Salame presenti in menù: {}", pizzaService.contaPizzePerNome("Salami"));
    }
}

