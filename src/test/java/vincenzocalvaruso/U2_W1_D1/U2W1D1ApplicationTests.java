package vincenzocalvaruso.U2_W1_D1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class U2W1D1ApplicationTests {
    @Value("${costo.coperto}")
    private double prezzoCoperto;

    @Test
    void testPrezzoMargherita() {
        // 1. Creo la pizza
        Pizza p = new Pizza("Pizza Margherita", 1104, 4.99);
        // 2. Verifico che il prezzo aspettato sia uguale a quello della pizza
        assertEquals(4.99, p.getPrezzo());
    }

    @Test
    void testTotaleOrdine() {
        // 1. Creo la pizza
        Tavolo t = new Tavolo(1L, 4, StatoTavolo.LIBERO);
        // 2. Creo l'ordine
        Ordine o = new Ordine(prezzoCoperto);
        // 3. Imposto tavolo, coperti e item ordinati
        o.setTavolo(t);
        o.setNumeroCoperti(2);
        o.getItemOrdine().add(new Pizza("Margherita", 1000, 5.00));

        // Calcolo atteso: 5.00 + (2 * 2.50) = 10.00
        assertEquals(10.00, o.getImportoTotale());
    }

    @Test
    void testCambioStatoTavolo() {
        // 1. Creo un Tavolo inizialmente LIBERO
        Tavolo t = new Tavolo(1L, 4, StatoTavolo.LIBERO);

        // 2. Cambio lo stato del tavolo 't' in OCCUPATO usando il setter
        t.setStatoTavolo(StatoTavolo.OCCUPATO);

        // 3. Uso assertEquals per verificare che t.getStatoTavolo() sia uguale a StatoTavolo.OCCUPATO
        assertEquals(StatoTavolo.OCCUPATO, t.getStatoTavolo());
    }


    @ParameterizedTest
    @CsvSource({
            // numCoperti, costoSingoloCoperto, prezzoPizza, totaleAtteso
            "2, 2.50, 5.00, 10.00",  // (2 * 2.50) + 5.00 = 10.00
            "4, 2.50, 10.00, 20.00" // (4 * 2.50) + 10.00 = 20.00
    })
    void testTotaleOrdineParametrizzato(int numCoperti, double costoCop, double prezzoPiz, double totaleAtteso) {
        // 1. Creo un tavolo
        Tavolo t = new Tavolo(1L, 10, StatoTavolo.LIBERO);

        // 2. Creo l'ordine
        Ordine o = new Ordine(costoCop);

        // 3. Imposto tavolo, coperti e item ordinati
        o.setTavolo(t);
        o.setNumeroCoperti(numCoperti);
        o.getItemOrdine().add(new Pizza("Test", 1000, prezzoPiz));

        assertEquals(totaleAtteso, o.getImportoTotale(), "Il calcolo del totale non torna!");
    }

    @Test
    void testEccezioneCopertiEccessivi() {
        // 1. Creo tavolo da 4 posti
        Tavolo t = new Tavolo(1L, 4, StatoTavolo.LIBERO);

        // 2. Creo ordine e setto 5 coperti
        Ordine o = new Ordine(prezzoCoperto);
        o.setTavolo(t);
        o.setNumeroCoperti(5);

        // 3. Verifico l'eccezione
        assertThrows(RuntimeException.class, o::controllaCapienza);
    }
}


