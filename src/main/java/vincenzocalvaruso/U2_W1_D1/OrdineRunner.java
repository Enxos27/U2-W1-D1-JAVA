package vincenzocalvaruso.U2_W1_D1;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrdineRunner implements CommandLineRunner {

    @Value("${costo.coperto}")
    private double prezzoCoperto;

    @Autowired
    private Menu menu; // Spring inietta il menu che hai già configurato

    @Override
    public void run(String... args) throws Exception {
        // 1. NEW: Tavolo è un'entità.
        // Rappresenta un dato specifico e se ne possono avere 50 diversi.
        // Spring non deve gestirlo perché ogni tavolo ha dati diversi (id, posti).
        Tavolo tavolo = new Tavolo(1, 4, StatoTavolo.OCCUPATO);
        // 2. NEW: Ordine è un oggetto "Temporaneo".
        // Nasce quando il cliente arriva e "muore" quando l'ordine è pagato.
        // Uso 'new' perché ogni ordine è unico e ha i suoi dati (ora, elementi).
        Ordine ordine = new Ordine(prezzoCoperto);
        ordine.setTavolo(tavolo);
        ordine.setNumeroCoperti(2);
        ordine.setNumeroOrdine(1);
        // 4. BEAN: 'menu' NON è creato con new. È un Bean iniettato con @Autowired.
        // Perché il menu è UNICO per tutta l'app (Singleton).
        // Spring lo crea una volta e lo distribuisce a chiunque ne abbia bisogno.
        ordine.getItemOrdine().add(menu.getPizzas().get(5));
        ordine.getItemOrdine().add(menu.getPizzas().get(3));
        ordine.getItemOrdine().add(menu.getPizzas().get(2));
        ordine.getItemOrdine().add(menu.getPizzas().get(0));
        ordine.getItemOrdine().add(menu.getDrinks().get(1));
        ordine.getItemOrdine().add(menu.getDrinks().get(1));
        ordine.getItemOrdine().add(menu.getDrinks().get(2));

        log.info("--- ORDINE ACQUISITO ---");
        log.info("Tavolo: {} | Coperti: {}", tavolo.getId(), ordine.getNumeroCoperti());
        log.info("Dettaglio prodotti:");

        // Ciclo gli elementi per stamparli uno per uno
        ordine.getItemOrdine().forEach(item -> {
            log.info("- {} : {}€", item.getNome(), String.format("%.2f", item.getPrezzo()));
        });

        log.info("-----------------------");
        log.info("Costo Coperto (a persona): {}€", String.format("%.2f", prezzoCoperto));
        log.info("TOTALE ORDINE: {}€", String.format("%.2f", ordine.getImportoTotale()));

    }
}
