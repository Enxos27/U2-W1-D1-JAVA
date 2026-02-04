package vincenzocalvaruso.U2_W1_D1;

import lombok.Data;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class Ordine {
    private List<MenuItem> itemOrdine = new ArrayList<>();
    private int numeroOrdine;
    private Tavolo tavolo;
    private StatoOrdine statoOrdine;
    private int numeroCoperti;
    private LocalTime oraAcquisizione;
    private double costoCoperto;


    public Ordine(double costoCoperto) {
        this.costoCoperto = costoCoperto;
        this.oraAcquisizione = LocalTime.now();
    }


    public double getImportoTotale() {
        double totaleOrdine = 0;
        for (MenuItem item : itemOrdine) {
            totaleOrdine += item.getPrezzo(); // <-- Uso il poliformismo, facendo l'verride del metodo .getPrezzo() su pizza,
            // posso ciclare MenuItem senza preoccuparmi di fare distinzione tra Drink, toppings e Pizza
        }
        totaleOrdine += (numeroCoperti * costoCoperto);
        return totaleOrdine;
    }

    public void controllaCapienza() {
        if (this.numeroCoperti > tavolo.getNumeroCopertiMax()) {
            throw new IllegalArgumentException("Tavolo troppo piccolo!");
        }
    }
}
