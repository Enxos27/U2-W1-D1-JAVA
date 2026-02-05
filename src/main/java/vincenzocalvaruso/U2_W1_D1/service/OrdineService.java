package vincenzocalvaruso.U2_W1_D1.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vincenzocalvaruso.U2_W1_D1.MenuItem;
import vincenzocalvaruso.U2_W1_D1.Ordine;
import vincenzocalvaruso.U2_W1_D1.StatoTavolo;
import vincenzocalvaruso.U2_W1_D1.Tavolo;
import vincenzocalvaruso.U2_W1_D1.repository.OrdineRepository;
import vincenzocalvaruso.U2_W1_D1.repository.TavoloRepository;

import java.util.List;

@Service
@Slf4j
public class OrdineService {

    @Autowired
    private OrdineRepository ordineRepo;
    @Autowired
    private TavoloRepository tavoloRepo;


    public Ordine creaNuovoOrdine(int coperti, Tavolo tavolo, List<MenuItem> items, double prezzoCoperto) {
        // Logica di controllo
        if (coperti > tavolo.getNumeroCopertiMax()) {
            throw new IllegalArgumentException("Numero coperti superiore alla capacità del tavolo!");
        }

        // Creazione oggetto
        Ordine o = new Ordine(coperti, tavolo, prezzoCoperto);
        o.setItemOrdine(items);

        // Aggiornamento stato tavolo
        tavolo.setStatoTavolo(StatoTavolo.OCCUPATO);
        tavoloRepo.save(tavolo);

        log.info("Salvataggio ordine per tavolo {}", tavolo.getId());
        return ordineRepo.save(o);
    }
}