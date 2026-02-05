package vincenzocalvaruso.U2_W1_D1;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Ordine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToMany(fetch = FetchType.EAGER) // <--- lo uso perchè sarebbe un operazione LAZY e non caricherebbe la lista
    private List<MenuItem> itemOrdine = new ArrayList<>();
    private int numeroOrdine;
    @ManyToOne
    private Tavolo tavolo;
    private StatoOrdine statoOrdine;
    private int numeroCoperti;
    private LocalTime oraAcquisizione;
    private double costoCoperto;


    public Ordine(double costoCoperto) {
        this.costoCoperto = costoCoperto;
        this.oraAcquisizione = LocalTime.now();
        this.itemOrdine = new ArrayList<>();
    }

    public Ordine(int numeroCoperti, Tavolo tavolo, double costoCoperto) {
        this.numeroCoperti = numeroCoperti;
        this.tavolo = tavolo;
        this.costoCoperto = costoCoperto;
        this.oraAcquisizione = LocalTime.now();
        this.statoOrdine = StatoOrdine.IN_CORSO; // Imposto un default
        this.itemOrdine = new ArrayList<>();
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
